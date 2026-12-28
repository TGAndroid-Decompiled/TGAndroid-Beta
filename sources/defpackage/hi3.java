package defpackage;
public final class hi3 {
    public static final hi3 c = new hi3(new Object());
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = t7f.a;
        d = "1";
        e = "2";
    }

    public hi3(gn7 gn7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hi3) {
                hi3 hi3Var = (hi3) obj;
                if (this.a == hi3Var.a && this.b == hi3Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
