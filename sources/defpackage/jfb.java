package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class jfb implements cnc {
    public final byte a;
    public final egb b;

    public jfb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        egb egbVar = this.b;
        switch (b) {
            case 0:
                xfb xfbVar = (xfb) obj;
                HashMap hashMap = egbVar.H;
                byte b2 = xfbVar.e;
                int i = xfbVar.f;
                long j = xfbVar.d;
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
                HashMap hashMap3 = egbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                egbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                egbVar.n = false;
                if (tL_stories_allStories != null) {
                    egbVar.a0(tL_stories_allStories, false, true, false);
                    egbVar.S(false);
                    egbVar.S(true);
                    return;
                }
                egbVar.p();
                egbVar.V();
                return;
        }
    }
}
