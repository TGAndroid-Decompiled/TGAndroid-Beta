package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class g8f implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static g8f d(byte... bArr) {
        bArr.getClass();
        v8f v8fVar = new v8f(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return uwf.a(v8fVar);
        } finally {
            try {
                v8fVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final g8f b(Class cls) {
        if (cls.isInstance(this)) {
            return (g8f) cls.cast(this);
        }
        throw new Exception(yz6.n("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
