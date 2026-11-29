package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class pte {
    public static final Object a(wl7 wl7Var, lm8 lm8Var, Serializable serializable) {
        wl7Var.getClass();
        lm8Var.getClass();
        Object obj = wl7Var.a.get(lm8Var);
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
