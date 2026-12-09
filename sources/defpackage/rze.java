package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class rze {
    public static final Object a(rp7 rp7Var, as8 as8Var, Serializable serializable) {
        rp7Var.getClass();
        as8Var.getClass();
        Object obj = rp7Var.a.get(as8Var);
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
