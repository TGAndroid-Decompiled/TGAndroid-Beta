package defpackage;
public final class ak3 {
    public final kg9 a;
    public final byte b;
    public final byte c;

    public ak3(kg9 kg9Var, int i, int i2) {
        pif.a(kg9Var, "Null dependency anInterface.");
        this.a = kg9Var;
        this.b = i;
        this.c = i2;
    }

    public static ak3 a(kg9 kg9Var) {
        return new ak3(kg9Var, 1, 0);
    }

    public static ak3 b(Class cls) {
        return new ak3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ak3) {
            ak3 ak3Var = (ak3) obj;
            if (this.a.equals(ak3Var.a) && this.b == ak3Var.b && this.c == ak3Var.c) {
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
                    tr7.i(le9.l(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return y40.k(sb, str2, "}");
    }

    public ak3(int i, int i2, Class cls) {
        this(kg9.a(cls), i, i2);
    }
}
