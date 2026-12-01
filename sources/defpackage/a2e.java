package defpackage;

import java.io.IOException;
public abstract class a2e {
    protected int zza;

    public final byte[] a() {
        try {
            lce lceVar = (lce) this;
            int e = lceVar.e();
            byte[] bArr = new byte[e];
            l6e l6eVar = new l6e(e, bArr);
            jle a = rke.c.a(lceVar.getClass());
            ac9 ac9Var = l6eVar.a;
            if (ac9Var == null) {
                ac9Var = new ac9(l6eVar);
            }
            a.c(lceVar, ac9Var);
            if (e - l6eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            kic.g(sw6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(jle jleVar);
}
