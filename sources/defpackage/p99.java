package defpackage;
public final class p99 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public p99(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final p99 a(p99 p99Var, String str) {
        p99 p99Var2;
        long j;
        String c = yaf.c(str, this.c);
        if (p99Var != null) {
            long j2 = p99Var.b;
            if (c.equals(yaf.c(str, p99Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    p99Var2 = null;
                    if (j5 + j3 == p99Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new p99(j5, j4, c);
                    }
                } else {
                    p99Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = p99Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new p99(j6, j4, c);
                    }
                }
                return p99Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p99.class == obj.getClass()) {
            p99 p99Var = (p99) obj;
            if (this.a == p99Var.a && this.b == p99Var.b && this.c.equals(p99Var.c)) {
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
        return ez6.p(sb, this.b, ")");
    }
}
