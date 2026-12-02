package defpackage;
public final class pg3 {
    public final t59 a;
    public final byte b;
    public final byte c;

    public pg3(t59 t59Var, int i, int i2) {
        x2f.a(t59Var, "Null dependency anInterface.");
        this.a = t59Var;
        this.b = i;
        this.c = i2;
    }

    public static pg3 a(t59 t59Var) {
        return new pg3(t59Var, 1, 0);
    }

    public static pg3 b(Class cls) {
        return new pg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pg3) {
            pg3 pg3Var = (pg3) obj;
            if (this.a.equals(pg3Var.a) && this.b == pg3Var.b && this.c == pg3Var.c) {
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
                    b37.c(dn9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return z00.k(sb, str2, "}");
    }

    public pg3(int i, int i2, Class cls) {
        this(t59.a(cls), i, i2);
    }
}
