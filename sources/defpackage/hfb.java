package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class hfb implements zmc {
    public final byte a;
    public final cgb b;

    public hfb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cgb cgbVar = this.b;
        switch (b) {
            case 0:
                vfb vfbVar = (vfb) obj;
                HashMap hashMap = cgbVar.H;
                byte b2 = vfbVar.e;
                int i = vfbVar.f;
                long j = vfbVar.d;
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
                HashMap hashMap3 = cgbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                cgbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                cgbVar.n = false;
                if (tL_stories_allStories != null) {
                    cgbVar.a0(tL_stories_allStories, false, true, false);
                    cgbVar.S(false);
                    cgbVar.S(true);
                    return;
                }
                cgbVar.p();
                cgbVar.V();
                return;
        }
    }
}
