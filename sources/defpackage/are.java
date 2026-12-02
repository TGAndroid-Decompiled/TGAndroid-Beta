package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class are implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static are d(byte... bArr) {
        bArr.getClass();
        pre preVar = new pre(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ydf.a(preVar);
        } finally {
            try {
                preVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final are b(Class cls) {
        if (cls.isInstance(this)) {
            return (are) cls.cast(this);
        }
        throw new Exception(jg4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
