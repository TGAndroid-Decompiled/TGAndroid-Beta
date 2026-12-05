package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class me4 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public me4(ze4 ze4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = ze4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        qg4 qg4Var;
        switch (this.a) {
            case 0:
                ze4 ze4Var = (ze4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    qg4Var = (qg4) ze4Var.n.get(str);
                } else {
                    qg4Var = (qg4) ze4Var.h.get(str);
                }
                qg4 qg4Var2 = qg4Var;
                if (qg4Var2 != null) {
                    Utilities.d.b(new l40(qg4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    ze4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                mdb mdbVar = (mdb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                mdbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = mdbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    mdbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            ydb ydbVar = mdbVar.k;
                            ydbVar.b.a.b(new wdb(ydbVar, peerStories, (byte) 0));
                        }
                    }
                    rt7.f(mdbVar.a).k(330, new Object[0]);
                    return;
                }
                return;
        }
    }

    public me4(mdb mdbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = mdbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
