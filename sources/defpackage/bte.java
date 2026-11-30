package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class bte {
    public static final Object a(bl7 bl7Var, bm8 bm8Var, Serializable serializable) {
        bl7Var.getClass();
        bm8Var.getClass();
        Object obj = bl7Var.a.get(bm8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        if (obj == null) {
            return serializable;
        }
        return obj;
    }
}
