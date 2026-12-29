package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class nlh implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static nlh d(byte... bArr) {
        bArr.getClass();
        cmh cmhVar = new cmh(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return zbi.a(cmhVar);
        } finally {
            try {
                cmhVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final nlh b(Class cls) {
        if (cls.isInstance(this)) {
            return (nlh) cls.cast(this);
        }
        throw new Exception(zt6.p("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
