package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class id4 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public id4(vd4 vd4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = vd4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        lf4 lf4Var;
        switch (this.a) {
            case 0:
                vd4 vd4Var = (vd4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    lf4Var = (lf4) vd4Var.n.get(str);
                } else {
                    lf4Var = (lf4) vd4Var.h.get(str);
                }
                lf4 lf4Var2 = lf4Var;
                if (lf4Var2 != null) {
                    Utilities.d.c(new x30(lf4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    vd4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                dbb dbbVar = (dbb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                dbbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = dbbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    dbbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            obb obbVar = dbbVar.k;
                            obbVar.b.a.c(new nbb(obbVar, peerStories, (byte) 0));
                        }
                    }
                    nr7.f(dbbVar.a).k(328, new Object[0]);
                    return;
                }
                return;
        }
    }

    public id4(dbb dbbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = dbbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
