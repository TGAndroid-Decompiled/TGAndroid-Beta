package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class b3e {
    protected int zza;

    public final byte[] a() {
        try {
            lde ldeVar = (lde) this;
            int e = ldeVar.e();
            byte[] bArr = new byte[e];
            l7e l7eVar = new l7e(e, bArr);
            jme a = rle.c.a(ldeVar.getClass());
            hxd hxdVar = l7eVar.a;
            hxd hxdVar2 = hxdVar;
            if (hxdVar == null) {
                ?? obj = new Object();
                Charset charset = qee.a;
                obj.a = l7eVar;
                l7eVar.a = obj;
                hxdVar2 = obj;
            }
            a.f(ldeVar, hxdVar2);
            if (e - l7eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            rkc.f(jg4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(jme jmeVar);
}
