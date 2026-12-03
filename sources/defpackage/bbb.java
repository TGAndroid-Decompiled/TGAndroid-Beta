package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class bbb implements pic {
    public final byte a;
    public final wbb b;

    public bbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                pbb pbbVar = (pbb) obj;
                HashMap hashMap = wbbVar.H;
                byte b2 = pbbVar.e;
                int i = pbbVar.f;
                long j = pbbVar.d;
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
                HashMap hashMap3 = wbbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                wbbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                wbbVar.n = false;
                if (tL_stories_allStories != null) {
                    wbbVar.a0(tL_stories_allStories, false, true, false);
                    wbbVar.S(false);
                    wbbVar.S(true);
                    return;
                }
                wbbVar.p();
                wbbVar.V();
                return;
        }
    }
}
