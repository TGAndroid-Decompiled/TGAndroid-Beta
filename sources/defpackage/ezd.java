package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class ezd {
    protected int zza;

    public final byte[] a() {
        try {
            p9e p9eVar = (p9e) this;
            int e = p9eVar.e();
            byte[] bArr = new byte[e];
            p3e p3eVar = new p3e(e, bArr);
            oie a = whe.c.a(p9eVar.getClass());
            ltd ltdVar = p3eVar.a;
            ltd ltdVar2 = ltdVar;
            if (ltdVar == null) {
                ?? obj = new Object();
                Charset charset = uae.a;
                obj.a = p3eVar;
                p3eVar.a = obj;
                ltdVar2 = obj;
            }
            a.f(p9eVar, ltdVar2);
            if (e - p3eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            wtb.j(me4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(oie oieVar);
}
