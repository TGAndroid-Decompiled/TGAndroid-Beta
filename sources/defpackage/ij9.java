package defpackage;
public final class ij9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public ij9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final ij9 a(ij9 ij9Var, String str) {
        ij9 ij9Var2;
        long j;
        String c = tpf.c(str, this.c);
        if (ij9Var != null) {
            long j2 = ij9Var.b;
            if (c.equals(tpf.c(str, ij9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    ij9Var2 = null;
                    if (j5 + j3 == ij9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new ij9(j5, j4, c);
                    }
                } else {
                    ij9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = ij9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new ij9(j6, j4, c);
                    }
                }
                return ij9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ij9.class == obj.getClass()) {
            ij9 ij9Var = (ij9) obj;
            if (this.a == ij9Var.a && this.b == ij9Var.b && this.c.equals(ij9Var.c)) {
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
        return jz6.q(sb, this.b, ")");
    }
}
