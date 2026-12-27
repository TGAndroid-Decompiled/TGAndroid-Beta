package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class uj4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public uj4(hk4 hk4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = hk4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        am4 am4Var;
        switch (this.a) {
            case 0:
                hk4 hk4Var = (hk4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    am4Var = (am4) hk4Var.n.get(str);
                } else {
                    am4Var = (am4) hk4Var.h.get(str);
                }
                am4 am4Var2 = am4Var;
                if (am4Var2 != null) {
                    Utilities.d.b(new e60(am4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    hk4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                npb npbVar = (npb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                npbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = npbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    npbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            ypb ypbVar = npbVar.k;
                            ypbVar.b.a.b(new xpb(ypbVar, peerStories, (byte) 0));
                        }
                    }
                    e38.f(npbVar.a).k(334, new Object[0]);
                    return;
                }
                return;
        }
    }

    public uj4(npb npbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = npbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
