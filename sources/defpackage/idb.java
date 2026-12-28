package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class idb implements d8f {
    public final byte a;
    public final deb b;

    public idb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        deb debVar = this.b;
        switch (b) {
            case 0:
                wdb wdbVar = (wdb) obj;
                HashMap hashMap = debVar.H;
                byte b2 = wdbVar.e;
                int i = wdbVar.f;
                long j = wdbVar.d;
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
                HashMap hashMap3 = debVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                debVar.f = (LongSparseIntArray) obj;
                return;
            default:
                phd phdVar = (phd) obj;
                debVar.n = false;
                if (phdVar != null) {
                    debVar.a0(phdVar, false, true, false);
                    debVar.S(false);
                    debVar.S(true);
                    return;
                }
                debVar.p();
                debVar.V();
                return;
        }
    }
}
