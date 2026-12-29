package defpackage;
public final class ci3 {
    public final sa9 a;
    public final byte b;
    public final byte c;

    public ci3(sa9 sa9Var, int i, int i2) {
        xyh.a(sa9Var, "Null dependency anInterface.");
        this.a = sa9Var;
        this.b = i;
        this.c = i2;
    }

    public static ci3 a(sa9 sa9Var) {
        return new ci3(sa9Var, 1, 0);
    }

    public static ci3 b(Class cls) {
        return new ci3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ci3) {
            ci3 ci3Var = (ci3) obj;
            if (this.a.equals(ci3Var.a) && this.b == ci3Var.b && this.c == ci3Var.c) {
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
                    dn7.j(mob.j(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return h50.k(sb, str2, "}");
    }

    public ci3(int i, int i2, Class cls) {
        this(sa9.a(cls), i, i2);
    }
}
