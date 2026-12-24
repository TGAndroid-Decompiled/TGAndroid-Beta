package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
public abstract class vae {
    protected int zza;

    public final byte[] a() {
        try {
            gle gleVar = (gle) this;
            int e = gleVar.e();
            byte[] bArr = new byte[e];
            ffe ffeVar = new ffe(e, bArr);
            due a = lte.c.a(gleVar.getClass());
            yfe yfeVar = ffeVar.a;
            yfe yfeVar2 = yfeVar;
            if (yfeVar == null) {
                ?? obj = new Object();
                Charset charset = lme.a;
                obj.a = ffeVar;
                ffeVar.a = obj;
                yfeVar2 = obj;
            }
            a.b(gleVar, yfeVar2);
            if (e - ffeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            xhc.h(ho4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(due dueVar);
}
