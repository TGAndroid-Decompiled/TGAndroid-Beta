package defpackage;
public final class vg3 {
    public final l79 a;
    public final byte b;
    public final byte c;

    public vg3(l79 l79Var, int i, int i2) {
        v4f.a(l79Var, "Null dependency anInterface.");
        this.a = l79Var;
        this.b = i;
        this.c = i2;
    }

    public static vg3 a(l79 l79Var) {
        return new vg3(l79Var, 1, 0);
    }

    public static vg3 b(Class cls) {
        return new vg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vg3) {
            vg3 vg3Var = (vg3) obj;
            if (this.a.equals(vg3Var.a) && this.b == vg3Var.b && this.c == vg3Var.c) {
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
                    s37.b(to9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return f10.k(sb, str2, "}");
    }

    public vg3(int i, int i2, Class cls) {
        this(l79.a(cls), i, i2);
    }
}
