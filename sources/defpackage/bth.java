package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class bth implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static bth d(byte... bArr) {
        bArr.getClass();
        qth qthVar = new qth(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return gli.a(qthVar);
        } finally {
            try {
                qthVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final bth b(Class cls) {
        if (cls.isInstance(this)) {
            return (bth) cls.cast(this);
        }
        throw new Exception(zo6.p("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
