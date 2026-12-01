package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class fab implements phc {
    public final byte a;
    public final abb b;

    public fab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                tab tabVar = (tab) obj;
                HashMap hashMap = abbVar.H;
                byte b2 = tabVar.e;
                int i = tabVar.f;
                long j = tabVar.d;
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
                HashMap hashMap3 = abbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                abbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                abbVar.n = false;
                if (tL_stories_allStories != null) {
                    abbVar.a0(tL_stories_allStories, false, true, false);
                    abbVar.S(false);
                    abbVar.S(true);
                    return;
                }
                abbVar.p();
                abbVar.V();
                return;
        }
    }
}
