package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class u4f {
    public static final Object a(ir7 ir7Var, mu8 mu8Var, Serializable serializable) {
        ir7Var.getClass();
        mu8Var.getClass();
        Object obj = ir7Var.a.get(mu8Var);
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
