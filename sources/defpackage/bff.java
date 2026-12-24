package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class bff {
    public static final Object a(qx7 qx7Var, a19 a19Var, Serializable serializable) {
        qx7Var.getClass();
        a19Var.getClass();
        Object obj = qx7Var.a.get(a19Var);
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
