package defpackage;
public final class cb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public cb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final cb9 a(cb9 cb9Var, String str) {
        cb9 cb9Var2;
        long j;
        String c = m1i.c(str, this.c);
        if (cb9Var != null) {
            long j2 = cb9Var.b;
            if (c.equals(m1i.c(str, cb9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    cb9Var2 = null;
                    if (j5 + j3 == cb9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new cb9(j5, j4, c);
                    }
                } else {
                    cb9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = cb9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new cb9(j6, j4, c);
                    }
                }
                return cb9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cb9.class == obj.getClass()) {
            cb9 cb9Var = (cb9) obj;
            if (this.a == cb9Var.a && this.b == cb9Var.b && this.c.equals(cb9Var.c)) {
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
        return ss6.r(sb, this.b, ")");
    }
}
