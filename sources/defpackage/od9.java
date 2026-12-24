package defpackage;
public final class od9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public od9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final od9 a(od9 od9Var, String str) {
        od9 od9Var2;
        long j;
        String c = ygf.c(str, this.c);
        if (od9Var != null) {
            long j2 = od9Var.b;
            if (c.equals(ygf.c(str, od9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    od9Var2 = null;
                    if (j5 + j3 == od9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new od9(j5, j4, c);
                    }
                } else {
                    od9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = od9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new od9(j6, j4, c);
                    }
                }
                return od9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && od9.class == obj.getClass()) {
            od9 od9Var = (od9) obj;
            if (this.a == od9Var.a && this.b == od9Var.b && this.c.equals(od9Var.c)) {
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
        return j47.p(sb, this.b, ")");
    }
}
