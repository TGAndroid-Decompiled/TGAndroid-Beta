package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class fte implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static fte d(byte... bArr) {
        bArr.getClass();
        ute uteVar = new ute(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ogf.a(uteVar);
        } finally {
            try {
                uteVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final fte b(Class cls) {
        if (cls.isInstance(this)) {
            return (fte) cls.cast(this);
        }
        throw new Exception(ah4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
