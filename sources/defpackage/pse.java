package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class pse implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static pse d(byte... bArr) {
        bArr.getClass();
        ete eteVar = new ete(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return pff.a(eteVar);
        } finally {
            try {
                eteVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final pse b(Class cls) {
        if (cls.isInstance(this)) {
            return (pse) cls.cast(this);
        }
        throw new Exception(tg4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
