package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class mrg implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static mrg d(byte... bArr) {
        bArr.getClass();
        bsg bsgVar = new bsg(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return igh.a(bsgVar);
        } finally {
            try {
                bsgVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final mrg b(Class cls) {
        if (cls.isInstance(this)) {
            return (mrg) cls.cast(this);
        }
        throw new Exception(qz6.o("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
