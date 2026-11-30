package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class mc4 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public mc4(zc4 zc4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = zc4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        pe4 pe4Var;
        switch (this.a) {
            case 0:
                zc4 zc4Var = (zc4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    pe4Var = (pe4) zc4Var.n.get(str);
                } else {
                    pe4Var = (pe4) zc4Var.h.get(str);
                }
                pe4 pe4Var2 = pe4Var;
                if (pe4Var2 != null) {
                    Utilities.d.c(new n30(pe4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    zc4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                z9b z9bVar = (z9b) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                z9bVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = z9bVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    z9bVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            kab kabVar = z9bVar.k;
                            kabVar.b.a.c(new jab(kabVar, peerStories, (byte) 0));
                        }
                    }
                    lq7.f(z9bVar.a).k(328, new Object[0]);
                    return;
                }
                return;
        }
    }

    public mc4(z9b z9bVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = z9bVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
