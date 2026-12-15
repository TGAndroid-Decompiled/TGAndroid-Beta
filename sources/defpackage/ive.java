package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class ive implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static ive d(byte... bArr) {
        bArr.getClass();
        xve xveVar = new xve(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return sif.a(xveVar);
        } finally {
            try {
                xveVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final ive b(Class cls) {
        if (cls.isInstance(this)) {
            return (ive) cls.cast(this);
        }
        throw new Exception(io4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
