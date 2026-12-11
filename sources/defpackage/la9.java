package defpackage;
public final class la9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public la9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final la9 a(la9 la9Var, String str) {
        la9 la9Var2;
        long j;
        String c = lbf.c(str, this.c);
        if (la9Var != null) {
            long j2 = la9Var.b;
            if (c.equals(lbf.c(str, la9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    la9Var2 = null;
                    if (j5 + j3 == la9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new la9(j5, j4, c);
                    }
                } else {
                    la9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = la9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new la9(j6, j4, c);
                    }
                }
                return la9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && la9.class == obj.getClass()) {
            la9 la9Var = (la9) obj;
            if (this.a == la9Var.a && this.b == la9Var.b && this.c.equals(la9Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.d;
        if (i == 0) {
            int hashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
            this.d = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return xz6.p(sb, this.b, ")");
    }
}
