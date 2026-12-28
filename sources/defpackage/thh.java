package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class thh implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static thh d(byte... bArr) {
        bArr.getClass();
        iih iihVar = new iih(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return i8i.a(iihVar);
        } finally {
            try {
                iihVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final thh b(Class cls) {
        if (cls.isInstance(this)) {
            return (thh) cls.cast(this);
        }
        throw new Exception(ss6.p("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
