package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class pye {
    public static final Object a(eo7 eo7Var, oq8 oq8Var, Serializable serializable) {
        eo7Var.getClass();
        oq8Var.getClass();
        Object obj = eo7Var.a.get(oq8Var);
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
