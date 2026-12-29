package defpackage;

import java.util.Arrays;
public final class owh {
    public final ewh a;
    public final Integer b;

    public owh(uk9 uk9Var) {
        this.a = (ewh) uk9Var.b;
        this.b = (Integer) uk9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof owh)) {
            return false;
        }
        owh owhVar = (owh) obj;
        if (kxh.a(this.a, owhVar.a) && kxh.a(this.b, owhVar.b) && kxh.a(null, null) && kxh.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
