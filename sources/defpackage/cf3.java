package defpackage;
public final class cf3 {
    public final y39 a;
    public final byte b;
    public final byte c;

    public cf3(y39 y39Var, int i, int i2) {
        v0f.a(y39Var, "Null dependency anInterface.");
        this.a = y39Var;
        this.b = i;
        this.c = i2;
    }

    public static cf3 a(y39 y39Var) {
        return new cf3(y39Var, 1, 0);
    }

    public static cf3 b(Class cls) {
        return new cf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cf3) {
            cf3 cf3Var = (cf3) obj;
            if (this.a.equals(cf3Var.a) && this.b == cf3Var.b && this.c == cf3Var.c) {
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
                    j17.c(jl9.j(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return b00.k(sb, str2, "}");
    }

    public cf3(int i, int i2, Class cls) {
        this(y39.a(cls), i, i2);
    }
}
