package defpackage;
public final class ua9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public ua9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final ua9 a(ua9 ua9Var, String str) {
        ua9 ua9Var2;
        long j;
        String c = tbf.c(str, this.c);
        if (ua9Var != null) {
            long j2 = ua9Var.b;
            if (c.equals(tbf.c(str, ua9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    ua9Var2 = null;
                    if (j5 + j3 == ua9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new ua9(j5, j4, c);
                    }
                } else {
                    ua9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = ua9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new ua9(j6, j4, c);
                    }
                }
                return ua9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ua9.class == obj.getClass()) {
            ua9 ua9Var = (ua9) obj;
            if (this.a == ua9Var.a && this.b == ua9Var.b && this.c.equals(ua9Var.c)) {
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
        return j07.p(sb, this.b, ")");
    }
}
