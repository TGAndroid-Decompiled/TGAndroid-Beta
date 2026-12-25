package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class hef {
    public static final Object a(cx7 cx7Var, b09 b09Var, Serializable serializable) {
        cx7Var.getClass();
        b09Var.getClass();
        Object obj = cx7Var.a.get(b09Var);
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
