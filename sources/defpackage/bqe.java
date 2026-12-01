package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class bqe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static bqe d(byte... bArr) {
        bArr.getClass();
        qqe qqeVar = new qqe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ycf.a(qqeVar);
        } finally {
            try {
                qqeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final bqe b(Class cls) {
        if (cls.isInstance(this)) {
            return (bqe) cls.cast(this);
        }
        throw new Exception(nf4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
