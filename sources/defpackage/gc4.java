package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class gc4 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public gc4(tc4 tc4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = tc4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        je4 je4Var;
        switch (this.a) {
            case 0:
                tc4 tc4Var = (tc4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    je4Var = (je4) tc4Var.n.get(str);
                } else {
                    je4Var = (je4) tc4Var.h.get(str);
                }
                je4 je4Var2 = je4Var;
                if (je4Var2 != null) {
                    Utilities.d.c(new n30(je4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    tc4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                s8b s8bVar = (s8b) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                s8bVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = s8bVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    s8bVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            d9b d9bVar = s8bVar.k;
                            d9bVar.b.a.c(new c9b(d9bVar, peerStories, (byte) 0));
                        }
                    }
                    ep7.f(s8bVar.a).k(328, new Object[0]);
                    return;
                }
                return;
        }
    }

    public gc4(s8b s8bVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = s8bVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
