package defpackage;

import java.io.IOException;
public abstract class o3g {
    protected int zza;

    public final byte[] a() {
        try {
            ydg ydgVar = (ydg) this;
            int e = ydgVar.e();
            byte[] bArr = new byte[e];
            y7g y7gVar = new y7g(e, bArr);
            vmg a = dmg.c.a(ydgVar.getClass());
            g9a g9aVar = y7gVar.a;
            if (g9aVar == null) {
                g9aVar = new g9a(y7gVar);
            }
            a.b(ydgVar, g9aVar);
            if (e - y7gVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            zwd.h(qz6.n("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(vmg vmgVar);
}
