package defpackage;
public final class n79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public n79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final n79 a(n79 n79Var, String str) {
        n79 n79Var2;
        long j;
        String c = eei.c(str, this.c);
        if (n79Var != null) {
            long j2 = n79Var.b;
            if (c.equals(eei.c(str, n79Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    n79Var2 = null;
                    if (j5 + j3 == n79Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new n79(j5, j4, c);
                    }
                } else {
                    n79Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = n79Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new n79(j6, j4, c);
                    }
                }
                return n79Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n79.class == obj.getClass()) {
            n79 n79Var = (n79) obj;
            if (this.a == n79Var.a && this.b == n79Var.b && this.c.equals(n79Var.c)) {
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
        return zo6.r(sb, this.b, ")");
    }
}
