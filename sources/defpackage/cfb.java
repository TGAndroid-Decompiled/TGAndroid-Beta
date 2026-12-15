package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class cfb implements qmc {
    public final byte a;
    public final yfb b;

    public cfb(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yfb yfbVar = this.b;
        switch (b) {
            case 0:
                rfb rfbVar = (rfb) obj;
                HashMap hashMap = yfbVar.H;
                byte b2 = rfbVar.e;
                int i = rfbVar.f;
                long j = rfbVar.d;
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
                HashMap hashMap3 = yfbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                yfbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                yfbVar.n = false;
                if (tL_stories_allStories != null) {
                    yfbVar.a0(tL_stories_allStories, false, true, false);
                    yfbVar.S(false);
                    yfbVar.S(true);
                    return;
                }
                yfbVar.p();
                yfbVar.V();
                return;
        }
    }
}
