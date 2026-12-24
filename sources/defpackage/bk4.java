package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class bk4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public bk4(ok4 ok4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = ok4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        hm4 hm4Var;
        switch (this.a) {
            case 0:
                ok4 ok4Var = (ok4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    hm4Var = (hm4) ok4Var.n.get(str);
                } else {
                    hm4Var = (hm4) ok4Var.h.get(str);
                }
                hm4 hm4Var2 = hm4Var;
                if (hm4Var2 != null) {
                    Utilities.d.b(new g60(hm4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    ok4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                upb upbVar = (upb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                upbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = upbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    upbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            fqb fqbVar = upbVar.k;
                            fqbVar.b.a.b(new eqb(fqbVar, peerStories, (byte) 0));
                        }
                    }
                    j38.f(upbVar.a).k(334, new Object[0]);
                    return;
                }
                return;
        }
    }

    public bk4(upb upbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = upbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
