package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class sph {
    public static final Object a(iq7 iq7Var, ms8 ms8Var, Serializable serializable) {
        iq7Var.getClass();
        ms8Var.getClass();
        Object obj = iq7Var.a.get(ms8Var);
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
