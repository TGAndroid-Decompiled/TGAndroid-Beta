package defpackage;
public final class v49 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public v49(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final v49 a(v49 v49Var, String str) {
        v49 v49Var2;
        long j;
        String c = b5f.c(str, this.c);
        if (v49Var != null) {
            long j2 = v49Var.b;
            if (c.equals(b5f.c(str, v49Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    v49Var2 = null;
                    if (j5 + j3 == v49Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new v49(j5, j4, c);
                    }
                } else {
                    v49Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = v49Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new v49(j6, j4, c);
                    }
                }
                return v49Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v49.class == obj.getClass()) {
            v49 v49Var = (v49) obj;
            if (this.a == v49Var.a && this.b == v49Var.b && this.c.equals(v49Var.c)) {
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
        return uv6.p(sb, this.b, ")");
    }
}
