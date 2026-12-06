package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class tye {
    public static final Object a(ko7 ko7Var, vq8 vq8Var, Serializable serializable) {
        ko7Var.getClass();
        vq8Var.getClass();
        Object obj = ko7Var.a.get(vq8Var);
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
