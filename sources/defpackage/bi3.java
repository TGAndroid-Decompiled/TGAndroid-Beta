package defpackage;
public final class bi3 {
    public final z89 a;
    public final byte b;
    public final byte c;

    public bi3(z89 z89Var, int i, int i2) {
        hvh.a(z89Var, "Null dependency anInterface.");
        this.a = z89Var;
        this.b = i;
        this.c = i2;
    }

    public static bi3 a(z89 z89Var) {
        return new bi3(z89Var, 1, 0);
    }

    public static bi3 b(Class cls) {
        return new bi3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bi3) {
            bi3 bi3Var = (bi3) obj;
            if (this.a.equals(bi3Var.a) && this.b == bi3Var.b && this.c == bi3Var.c) {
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
                    yl7.j(emb.j(b2, "Unsupported injection: "));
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

    public bi3(int i, int i2, Class cls) {
        this(z89.a(cls), i, i2);
    }
}
