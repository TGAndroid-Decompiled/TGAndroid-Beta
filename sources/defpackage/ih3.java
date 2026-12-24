package defpackage;
public final class ih3 {
    public final kb9 a;
    public final byte b;
    public final byte c;

    public ih3(kb9 kb9Var, int i, int i2) {
        waf.a(kb9Var, "Null dependency anInterface.");
        this.a = kb9Var;
        this.b = i;
        this.c = i2;
    }

    public static ih3 a(kb9 kb9Var) {
        return new ih3(kb9Var, 1, 0);
    }

    public static ih3 b(Class cls) {
        return new ih3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ih3) {
            ih3 ih3Var = (ih3) obj;
            if (this.a.equals(ih3Var.a) && this.b == ih3Var.b && this.c == ih3Var.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        if (b == 1) {
            str = "required";
        } else if (b == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 == 2) {
                    str2 = "deferred";
                } else {
                    o67.b(nu9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return o40.l(sb, str2, "}");
    }

    public ih3(int i, int i2, Class cls) {
        this(kb9.a(cls), i, i2);
    }
}
