package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class te4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public te4(gf4 gf4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = gf4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        xg4 xg4Var;
        switch (this.a) {
            case 0:
                gf4 gf4Var = (gf4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    xg4Var = (xg4) gf4Var.n.get(str);
                } else {
                    xg4Var = (xg4) gf4Var.h.get(str);
                }
                xg4 xg4Var2 = xg4Var;
                if (xg4Var2 != null) {
                    Utilities.d.b(new v40(xg4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    gf4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                meb mebVar = (meb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                mebVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = mebVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    mebVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            xeb xebVar = mebVar.k;
                            xebVar.b.a.b(new web(xebVar, peerStories, (byte) 0));
                        }
                    }
                    ru7.f(mebVar.a).k(330, new Object[0]);
                    return;
                }
                return;
        }
    }

    public te4(meb mebVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = mebVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
