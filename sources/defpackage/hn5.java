package defpackage;

import j$.util.Objects;
public final class hn5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public hn5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        m7f.p(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hn5) {
                hn5 hn5Var = (hn5) obj;
                if (this.b == hn5Var.b && Double.compare(this.c, hn5Var.c) == 0 && this.a.equals(hn5Var.a) && Objects.equals(this.d, hn5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), Double.valueOf(this.c), this.d);
    }

    public hn5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
