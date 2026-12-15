package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class q1f {
    public static final Object a(dq7 dq7Var, ts8 ts8Var, Serializable serializable) {
        dq7Var.getClass();
        ts8Var.getClass();
        Object obj = dq7Var.a.get(ts8Var);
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
