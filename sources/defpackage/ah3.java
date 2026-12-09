package defpackage;
public final class ah3 {
    public final r89 a;
    public final byte b;
    public final byte c;

    public ah3(r89 r89Var, int i, int i2) {
        q5f.a(r89Var, "Null dependency anInterface.");
        this.a = r89Var;
        this.b = i;
        this.c = i2;
    }

    public static ah3 a(r89 r89Var) {
        return new ah3(r89Var, 1, 0);
    }

    public static ah3 b(Class cls) {
        return new ah3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ah3) {
            ah3 ah3Var = (ah3) obj;
            if (this.a.equals(ah3Var.a) && this.b == ah3Var.b && this.c == ah3Var.c) {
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
                    w47.b(op9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return k10.k(sb, str2, "}");
    }

    public ah3(int i, int i2, Class cls) {
        this(r89.a(cls), i, i2);
    }
}
