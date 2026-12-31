package defpackage;

import java.io.IOException;
public abstract class e5h {
    protected int zza;

    public final byte[] a() {
        try {
            ofh ofhVar = (ofh) this;
            int e = ofhVar.e();
            byte[] bArr = new byte[e];
            o9h o9hVar = new o9h(e, bArr);
            koh a = tnh.c.a(ofhVar.getClass());
            w6b w6bVar = o9hVar.a;
            if (w6bVar == null) {
                w6bVar = new w6b(o9hVar);
            }
            a.b(ofhVar, w6bVar);
            if (e - o9hVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            v8f.h(zo6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(koh kohVar);
}
