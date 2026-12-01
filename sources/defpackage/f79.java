package defpackage;
public final class f79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public f79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final f79 a(f79 f79Var, String str) {
        f79 f79Var2;
        long j;
        String c = a8f.c(str, this.c);
        if (f79Var != null) {
            long j2 = f79Var.b;
            if (c.equals(a8f.c(str, f79Var.c))) {
                long j3 = this.b;
                long j4 = -1;
                if (j3 != -1) {
                    j = j2;
                    long j5 = this.a;
                    f79Var2 = null;
                    if (j5 + j3 == f79Var.a) {
                        if (j != -1) {
                            j4 = j3 + j;
                        }
                        return new f79(j5, j4, c);
                    }
                } else {
                    f79Var2 = null;
                    j = j2;
                }
                if (j != -1) {
                    long j6 = f79Var.a;
                    if (j6 + j == this.a) {
                        if (j3 != -1) {
                            j4 = j + j3;
                        }
                        return new f79(j6, j4, c);
                    }
                }
                return f79Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f79.class == obj.getClass()) {
            f79 f79Var = (f79) obj;
            if (this.a == f79Var.a && this.b == f79Var.b && this.c.equals(f79Var.c)) {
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
