package defpackage;

import java.io.IOException;
public abstract class h5e {
    protected int zza;

    public final byte[] a() {
        try {
            rfe rfeVar = (rfe) this;
            int e = rfeVar.e();
            byte[] bArr = new byte[e];
            r9e r9eVar = new r9e(e, bArr);
            ooe a = wne.c.a(rfeVar.getClass());
            r6d r6dVar = r9eVar.a;
            if (r6dVar == null) {
                r6dVar = new r6d(r9eVar);
            }
            a.a(rfeVar, r6dVar);
            if (e - r9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            odc.g(ah4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(ooe ooeVar);
}
