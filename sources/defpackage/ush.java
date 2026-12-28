package defpackage;

import java.util.Arrays;
public final class ush {
    public final ksh a;
    public final Integer b;

    public ush(ck9 ck9Var) {
        this.a = (ksh) ck9Var.b;
        this.b = (Integer) ck9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ush)) {
            return false;
        }
        ush ushVar = (ush) obj;
        if (tth.a(this.a, ushVar.a) && tth.a(this.b, ushVar.b) && tth.a(null, null) && tth.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
