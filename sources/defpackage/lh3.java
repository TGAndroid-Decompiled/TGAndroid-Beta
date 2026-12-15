package defpackage;
public final class lh3 {
    public final n99 a;
    public final byte b;
    public final byte c;

    public lh3(n99 n99Var, int i, int i2) {
        n7f.a(n99Var, "Null dependency anInterface.");
        this.a = n99Var;
        this.b = i;
        this.c = i2;
    }

    public static lh3 a(n99 n99Var) {
        return new lh3(n99Var, 1, 0);
    }

    public static lh3 b(Class cls) {
        return new lh3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lh3) {
            lh3 lh3Var = (lh3) obj;
            if (this.a.equals(lh3Var.a) && this.b == lh3Var.b && this.c == lh3Var.c) {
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
                    j57.a(qs9.j(b2, "Unsupported injection: "));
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

    public lh3(int i, int i2, Class cls) {
        this(n99.a(cls), i, i2);
    }
}
