package defpackage;
public final class dk9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public dk9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final dk9 a(dk9 dk9Var, String str) {
        dk9 dk9Var2;
        long j;
        String c = oah.c(str, this.c);
        if (dk9Var != null) {
            long j2 = dk9Var.b;
            if (c.equals(oah.c(str, dk9Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    dk9Var2 = null;
                    if (j5 + j3 == dk9Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new dk9(j5, j4, c);
                    }
                } else {
                    dk9Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = dk9Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new dk9(j6, j4, c);
                    }
                }
                return dk9Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dk9.class == obj.getClass()) {
            dk9 dk9Var = (dk9) obj;
            if (this.a == dk9Var.a && this.b == dk9Var.b && this.c.equals(dk9Var.c)) {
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
        return qz6.q(sb, this.b, ")");
    }
}
