package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class ocf {
    public static final Object a(fw7 fw7Var, nz8 nz8Var, Serializable serializable) {
        fw7Var.getClass();
        nz8Var.getClass();
        Object obj = fw7Var.a.get(nz8Var);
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
