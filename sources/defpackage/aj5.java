package defpackage;

import j$.util.Objects;
public final class aj5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public aj5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        u0f.p(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aj5) {
                aj5 aj5Var = (aj5) obj;
                if (this.b == aj5Var.b && Double.compare(this.c, aj5Var.c) == 0 && this.a.equals(aj5Var.a) && Objects.equals(this.d, aj5Var.d)) {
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

    public aj5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
