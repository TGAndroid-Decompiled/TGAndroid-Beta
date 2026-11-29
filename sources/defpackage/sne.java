package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class sne implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static sne d(byte... bArr) {
        bArr.getClass();
        hoe hoeVar = new hoe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return maf.a(hoeVar);
        } finally {
            try {
                hoeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final sne b(Class cls) {
        if (cls.isInstance(this)) {
            return (sne) cls.cast(this);
        }
        throw new Exception(te4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
