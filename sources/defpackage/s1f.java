package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class s1f {
    public static final Object a(eq7 eq7Var, us8 us8Var, Serializable serializable) {
        eq7Var.getClass();
        us8Var.getClass();
        Object obj = eq7Var.a.get(us8Var);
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
