package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class g1f {
    public static final Object a(aq7 aq7Var, qs8 qs8Var, Serializable serializable) {
        aq7Var.getClass();
        qs8Var.getClass();
        Object obj = aq7Var.a.get(qs8Var);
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
