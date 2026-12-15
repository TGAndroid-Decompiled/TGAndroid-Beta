package defpackage;
public final class sb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public sb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final sb9 a(sb9 sb9Var, String str) {
        sb9 sb9Var2;
        long j;
        String c = sdf.c(str, this.c);
        if (sb9Var != null) {
            long j2 = sb9Var.b;
            if (c.equals(sdf.c(str, sb9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    sb9Var2 = null;
                    if (j5 + j3 == sb9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new sb9(j5, j4, c);
                    }
                } else {
                    sb9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = sb9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new sb9(j6, j4, c);
                    }
                }
                return sb9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sb9.class == obj.getClass()) {
            sb9 sb9Var = (sb9) obj;
            if (this.a == sb9Var.a && this.b == sb9Var.b && this.c.equals(sb9Var.c)) {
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
        return g37.p(sb, this.b, ")");
    }
}
