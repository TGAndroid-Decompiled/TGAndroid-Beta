package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class jth {
    public static final Object a(nr7 nr7Var, eu8 eu8Var, Serializable serializable) {
        nr7Var.getClass();
        eu8Var.getClass();
        Object obj = nr7Var.a.get(eu8Var);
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
