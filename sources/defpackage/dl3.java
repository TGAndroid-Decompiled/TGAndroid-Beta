package defpackage;
public final class dl3 {
    public final eh9 a;
    public final byte b;
    public final byte c;

    public dl3(eh9 eh9Var, int i, int i2) {
        vjf.a(eh9Var, "Null dependency anInterface.");
        this.a = eh9Var;
        this.b = i;
        this.c = i2;
    }

    public static dl3 a(eh9 eh9Var) {
        return new dl3(eh9Var, 1, 0);
    }

    public static dl3 b(Class cls) {
        return new dl3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dl3) {
            dl3 dl3Var = (dl3) obj;
            if (this.a.equals(dl3Var.a) && this.b == dl3Var.b && this.c == dl3Var.c) {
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
                    rs7.h(bxb.i(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return y50.k(sb, str2, "}");
    }

    public dl3(int i, int i2, Class cls) {
        this(eh9.a(cls), i, i2);
    }
}
