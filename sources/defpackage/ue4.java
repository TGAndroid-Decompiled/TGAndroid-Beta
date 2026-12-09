package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class ue4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ue4(hf4 hf4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = hf4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        yg4 yg4Var;
        switch (this.a) {
            case 0:
                hf4 hf4Var = (hf4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    yg4Var = (yg4) hf4Var.n.get(str);
                } else {
                    yg4Var = (yg4) hf4Var.h.get(str);
                }
                yg4 yg4Var2 = yg4Var;
                if (yg4Var2 != null) {
                    Utilities.d.b(new v40(yg4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    hf4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                reb rebVar = (reb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                rebVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = rebVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    rebVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            cfb cfbVar = rebVar.k;
                            cfbVar.b.a.b(new bfb(cfbVar, peerStories, (byte) 0));
                        }
                    }
                    dv7.f(rebVar.a).k(330, new Object[0]);
                    return;
                }
                return;
        }
    }

    public ue4(reb rebVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = rebVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
