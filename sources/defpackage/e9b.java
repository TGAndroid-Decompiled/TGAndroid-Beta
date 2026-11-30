package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class e9b implements ngc {
    public final byte a;
    public final z9b b;

    public e9b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                s9b s9bVar = (s9b) obj;
                HashMap hashMap = z9bVar.H;
                byte b2 = s9bVar.e;
                int i = s9bVar.f;
                long j = s9bVar.d;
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
                HashMap hashMap3 = z9bVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                z9bVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                z9bVar.n = false;
                if (tL_stories_allStories != null) {
                    z9bVar.a0(tL_stories_allStories, false, true, false);
                    z9bVar.S(false);
                    z9bVar.S(true);
                    return;
                }
                z9bVar.p();
                z9bVar.V();
                return;
        }
    }
}
