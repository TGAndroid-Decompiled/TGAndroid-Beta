package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class v4e {
    protected int zza;

    public final byte[] a() {
        try {
            ffe ffeVar = (ffe) this;
            int e = ffeVar.e();
            byte[] bArr = new byte[e];
            f9e f9eVar = new f9e(e, bArr);
            doe a = lne.c.a(ffeVar.getClass());
            crd crdVar = f9eVar.a;
            crd crdVar2 = crdVar;
            if (crdVar == null) {
                ?? obj = new Object();
                Charset charset = kge.a;
                obj.a = f9eVar;
                f9eVar.a = obj;
                crdVar2 = obj;
            }
            a.f(ffeVar, crdVar2);
            if (e - f9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            lec.g(xg4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(doe doeVar);
}
