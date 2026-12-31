package defpackage;
public final class kg3 {
    public final k59 a;
    public final byte b;
    public final byte c;

    public kg3(k59 k59Var, int i, int i2) {
        d7i.a(k59Var, "Null dependency anInterface.");
        this.a = k59Var;
        this.b = i;
        this.c = i2;
    }

    public static kg3 a(k59 k59Var) {
        return new kg3(k59Var, 1, 0);
    }

    public static kg3 b(Class cls) {
        return new kg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kg3) {
            kg3 kg3Var = (kg3) obj;
            if (this.a.equals(kg3Var.a) && this.b == kg3Var.b && this.c == kg3Var.c) {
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
                    xi7.j(loa.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return c50.k(sb, str2, "}");
    }

    public kg3(int i, int i2, Class cls) {
        this(k59.a(cls), i, i2);
    }
}
