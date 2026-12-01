package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class iab implements shc {
    public final byte a;
    public final dbb b;

    public iab(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                wab wabVar = (wab) obj;
                HashMap hashMap = dbbVar.H;
                byte b2 = wabVar.e;
                int i = wabVar.f;
                long j = wabVar.d;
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
                HashMap hashMap3 = dbbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                dbbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                dbbVar.n = false;
                if (tL_stories_allStories != null) {
                    dbbVar.a0(tL_stories_allStories, false, true, false);
                    dbbVar.S(false);
                    dbbVar.S(true);
                    return;
                }
                dbbVar.p();
                dbbVar.V();
                return;
        }
    }
}
