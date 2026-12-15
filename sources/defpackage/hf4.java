package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class hf4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public hf4(uf4 uf4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = uf4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        lh4 lh4Var;
        switch (this.a) {
            case 0:
                uf4 uf4Var = (uf4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    lh4Var = (lh4) uf4Var.n.get(str);
                } else {
                    lh4Var = (lh4) uf4Var.h.get(str);
                }
                lh4 lh4Var2 = lh4Var;
                if (lh4Var2 != null) {
                    Utilities.d.b(new w40(lh4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    uf4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                yfb yfbVar = (yfb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                yfbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = yfbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    yfbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            jgb jgbVar = yfbVar.k;
                            jgbVar.b.a.b(new igb(jgbVar, peerStories, (byte) 0));
                        }
                    }
                    ov7.f(yfbVar.a).k(330, new Object[0]);
                    return;
                }
                return;
        }
    }

    public hf4(yfb yfbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = yfbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
