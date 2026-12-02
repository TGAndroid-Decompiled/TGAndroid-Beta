package defpackage;

import j$.util.Objects;
public final class sk5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public sk5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        w2f.p(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sk5) {
                sk5 sk5Var = (sk5) obj;
                if (this.b == sk5Var.b && Double.compare(this.c, sk5Var.c) == 0 && this.a.equals(sk5Var.a) && Objects.equals(this.d, sk5Var.d)) {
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

    public sk5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
