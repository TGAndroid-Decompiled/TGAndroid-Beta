package defpackage;

import java.io.IOException;
public abstract class qxg {
    protected int zza;

    public final byte[] a() {
        try {
            a8h a8hVar = (a8h) this;
            int e = a8hVar.e();
            byte[] bArr = new byte[e];
            a2h a2hVar = new a2h(e, bArr);
            wgh a = egh.c.a(a8hVar.getClass());
            ovf ovfVar = a2hVar.a;
            if (ovfVar == null) {
                ovfVar = new ovf(a2hVar);
            }
            a.a(a8hVar, ovfVar);
            if (e - a2hVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            cze.g(zt6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(wgh wghVar);
}
