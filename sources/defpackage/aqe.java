package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class aqe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static aqe d(byte... bArr) {
        bArr.getClass();
        pqe pqeVar = new pqe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return xcf.a(pqeVar);
        } finally {
            try {
                pqeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final aqe b(Class cls) {
        if (cls.isInstance(this)) {
            return (aqe) cls.cast(this);
        }
        throw new Exception(of4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
