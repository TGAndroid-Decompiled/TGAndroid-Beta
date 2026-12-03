package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class a3e {
    protected int zza;

    public final byte[] a() {
        try {
            kde kdeVar = (kde) this;
            int e = kdeVar.e();
            byte[] bArr = new byte[e];
            k7e k7eVar = new k7e(e, bArr);
            ime a = qle.c.a(kdeVar.getClass());
            gxd gxdVar = k7eVar.a;
            gxd gxdVar2 = gxdVar;
            if (gxdVar == null) {
                ?? obj = new Object();
                Charset charset = pee.a;
                obj.a = k7eVar;
                k7eVar.a = obj;
                gxdVar2 = obj;
            }
            a.f(kdeVar, gxdVar2);
            if (e - k7eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            qkc.f(ig4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(ime imeVar);
}
