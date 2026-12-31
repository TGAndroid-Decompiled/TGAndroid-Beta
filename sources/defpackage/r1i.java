package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class r1i {
    public static final Object a(in7 in7Var, hp8 hp8Var, Serializable serializable) {
        in7Var.getClass();
        hp8Var.getClass();
        Object obj = in7Var.a.get(hp8Var);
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
