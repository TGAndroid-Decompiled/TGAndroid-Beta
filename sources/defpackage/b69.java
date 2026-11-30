package defpackage;
public final class b69 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public b69(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final b69 a(b69 b69Var, String str) {
        b69 b69Var2;
        long j;
        String c = w6f.c(str, this.c);
        if (b69Var != null) {
            long j2 = b69Var.b;
            if (c.equals(w6f.c(str, b69Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    b69Var2 = null;
                    if (j5 + j3 == b69Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new b69(j5, j4, c);
                    }
                } else {
                    b69Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = b69Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new b69(j6, j4, c);
                    }
                }
                return b69Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b69.class == obj.getClass()) {
            b69 b69Var = (b69) obj;
            if (this.a == b69Var.a && this.b == b69Var.b && this.c.equals(b69Var.c)) {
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
        return uv6.q(sb, this.b, ")");
    }
}
