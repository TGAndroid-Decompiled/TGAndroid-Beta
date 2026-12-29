package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class cfb implements ubf {
    public final byte a;
    public final xfb b;

    public cfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                pfb pfbVar = (pfb) obj;
                HashMap hashMap = xfbVar.H;
                byte b2 = pfbVar.e;
                int i = pfbVar.f;
                long j = pfbVar.d;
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
                HashMap hashMap3 = xfbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                xfbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                jkd jkdVar = (jkd) obj;
                xfbVar.n = false;
                if (jkdVar != null) {
                    xfbVar.a0(jkdVar, false, true, false);
                    xfbVar.S(false);
                    xfbVar.S(true);
                    return;
                }
                xfbVar.p();
                xfbVar.V();
                return;
        }
    }
}
