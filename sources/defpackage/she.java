package defpackage;

import java.io.IOException;
public abstract class she {
    protected int zza;

    public final byte[] a() {
        try {
            dse dseVar = (dse) this;
            int e = dseVar.e();
            byte[] bArr = new byte[e];
            dme dmeVar = new dme(e, bArr);
            b1f a = j0f.c.a(dseVar.getClass());
            grd grdVar = dmeVar.a;
            if (grdVar == null) {
                grdVar = new grd(dmeVar);
            }
            a.f(dseVar, grdVar);
            if (e - dmeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            nhc.k(ny6.m("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(b1f b1fVar);
}
