package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class ize {
    public static final Object a(ep7 ep7Var, qr8 qr8Var, Serializable serializable) {
        ep7Var.getClass();
        qr8Var.getClass();
        Object obj = ep7Var.a.get(qr8Var);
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
