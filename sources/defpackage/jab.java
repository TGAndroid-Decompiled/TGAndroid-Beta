package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class jab implements vhc {
    public final byte a;
    public final ebb b;

    public jab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ebb ebbVar = this.b;
        switch (b) {
            case 0:
                xab xabVar = (xab) obj;
                HashMap hashMap = ebbVar.H;
                byte b2 = xabVar.e;
                int i = xabVar.f;
                long j = xabVar.d;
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
                HashMap hashMap3 = ebbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                ebbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                ebbVar.n = false;
                if (tL_stories_allStories != null) {
                    ebbVar.a0(tL_stories_allStories, false, true, false);
                    ebbVar.S(false);
                    ebbVar.S(true);
                    return;
                }
                ebbVar.p();
                ebbVar.V();
                return;
        }
    }
}
