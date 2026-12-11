package defpackage;

import j$.util.Objects;
public final class jm5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public jm5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        g5f.p(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jm5) {
                jm5 jm5Var = (jm5) obj;
                if (this.b == jm5Var.b && Double.compare(this.c, jm5Var.c) == 0 && this.a.equals(jm5Var.a) && Objects.equals(this.d, jm5Var.d)) {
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

    public jm5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
