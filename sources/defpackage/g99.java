package defpackage;
public final class g99 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public g99(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final g99 a(g99 g99Var, String str) {
        g99 g99Var2;
        long j;
        String c = saf.c(str, this.c);
        if (g99Var != null) {
            long j2 = g99Var.b;
            if (c.equals(saf.c(str, g99Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    g99Var2 = null;
                    if (j5 + j3 == g99Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new g99(j5, j4, c);
                    }
                } else {
                    g99Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = g99Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new g99(j6, j4, c);
                    }
                }
                return g99Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g99.class == obj.getClass()) {
            g99 g99Var = (g99) obj;
            if (this.a == g99Var.a && this.b == g99Var.b && this.c.equals(g99Var.c)) {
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
        return wx6.q(sb, this.b, ")");
    }
}
