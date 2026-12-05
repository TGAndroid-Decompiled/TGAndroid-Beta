package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class q4e {
    protected int zza;

    public final byte[] a() {
        try {
            afe afeVar = (afe) this;
            int e = afeVar.e();
            byte[] bArr = new byte[e];
            a9e a9eVar = new a9e(e, bArr);
            xne a = fne.c.a(afeVar.getClass());
            wyd wydVar = a9eVar.a;
            wyd wydVar2 = wydVar;
            if (wydVar == null) {
                ?? obj = new Object();
                Charset charset = fge.a;
                obj.a = a9eVar;
                a9eVar.a = obj;
                wydVar2 = obj;
            }
            a.f(afeVar, wydVar2);
            if (e - a9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            ucc.g(wx6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(xne xneVar);
}
