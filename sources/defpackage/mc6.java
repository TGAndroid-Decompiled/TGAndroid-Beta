package defpackage;
public final class mc6 {
    public final Object a;
    public final String b;

    public mc6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mc6) {
                mc6 mc6Var = (mc6) obj;
                if (this.a == mc6Var.a && this.b.equals(mc6Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
