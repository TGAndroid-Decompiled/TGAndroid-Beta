package defpackage;
public final class a79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public a79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final a79 a(a79 a79Var, String str) {
        a79 a79Var2;
        long j;
        String c = w7f.c(str, this.c);
        if (a79Var != null) {
            long j2 = a79Var.b;
            if (c.equals(w7f.c(str, a79Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    a79Var2 = null;
                    if (j5 + j3 == a79Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new a79(j5, j4, c);
                    }
                } else {
                    a79Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = a79Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new a79(j6, j4, c);
                    }
                }
                return a79Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a79.class == obj.getClass()) {
            a79 a79Var = (a79) obj;
            if (this.a == a79Var.a && this.b == a79Var.b && this.c.equals(a79Var.c)) {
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
        return rw6.q(sb, this.b, ")");
    }
}
