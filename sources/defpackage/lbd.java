package defpackage;

import java.util.Arrays;
public final class lbd implements vn {
    public static final lbd c;
    public final boolean a;
    public final String b;

    static {
        qkc qkcVar = new qkc((byte) 7, false);
        qkcVar.b = Boolean.FALSE;
        c = new lbd(qkcVar);
    }

    public lbd(qkc qkcVar) {
        this.a = ((Boolean) qkcVar.b).booleanValue();
        this.b = (String) qkcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lbd)) {
            return false;
        }
        lbd lbdVar = (lbd) obj;
        if (txe.a(null, null) && this.a == lbdVar.a && txe.a(this.b, lbdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
