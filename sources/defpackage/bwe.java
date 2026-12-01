package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class bwe {
    public static final Object a(dn7 dn7Var, qo8 qo8Var, Serializable serializable) {
        dn7Var.getClass();
        qo8Var.getClass();
        Object obj = dn7Var.a.get(qo8Var);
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
