package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class awe {
    public static final Object a(dn7 dn7Var, po8 po8Var, Serializable serializable) {
        dn7Var.getClass();
        po8Var.getClass();
        Object obj = dn7Var.a.get(po8Var);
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
