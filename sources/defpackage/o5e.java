package defpackage;

import java.io.IOException;
public abstract class o5e {
    protected int zza;

    public final byte[] a() {
        try {
            yfe yfeVar = (yfe) this;
            int e = yfeVar.e();
            byte[] bArr = new byte[e];
            y9e y9eVar = new y9e(e, bArr);
            woe a = eoe.c.a(yfeVar.getClass());
            ehd ehdVar = y9eVar.a;
            if (ehdVar == null) {
                ehdVar = new ehd(y9eVar);
            }
            a.b(yfeVar, ehdVar);
            if (e - y9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            ffc.g(bh4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(woe woeVar);
}
