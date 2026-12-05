package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class rcb implements fkc {
    public final byte a;
    public final mdb b;

    public rcb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mdb mdbVar = this.b;
        switch (b) {
            case 0:
                fdb fdbVar = (fdb) obj;
                HashMap hashMap = mdbVar.H;
                byte b2 = fdbVar.e;
                int i = fdbVar.f;
                long j = fdbVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            return;
                        }
                        return;
                    }
                    return;
                }
                HashMap hashMap3 = mdbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                mdbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                mdbVar.n = false;
                if (tL_stories_allStories != null) {
                    mdbVar.a0(tL_stories_allStories, false, true, false);
                    mdbVar.S(false);
                    mdbVar.S(true);
                    return;
                }
                mdbVar.p();
                mdbVar.V();
                return;
        }
    }
}
