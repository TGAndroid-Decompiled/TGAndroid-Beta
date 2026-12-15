package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class u1f {
    public static final Object a(gq7 gq7Var, ws8 ws8Var, Serializable serializable) {
        gq7Var.getClass();
        ws8Var.getClass();
        Object obj = gq7Var.a.get(ws8Var);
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
