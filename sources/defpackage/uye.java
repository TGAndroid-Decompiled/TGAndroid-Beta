package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class uye implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static uye d(byte... bArr) {
        bArr.getClass();
        jze jzeVar = new jze(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return vlf.a(jzeVar);
        } finally {
            try {
                jzeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final uye b(Class cls) {
        if (cls.isInstance(this)) {
            return (uye) cls.cast(this);
        }
        throw new Exception(ho4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
