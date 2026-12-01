package defpackage;

import j$.util.Objects;
public final class hk1 implements fk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final a26 d;

    public hk1(long j, long j2, boolean z, a26 a26Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        x1f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = a26Var;
    }

    @Override
    public final kq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hk1.class == obj.getClass()) {
                hk1 hk1Var = (hk1) obj;
                if (this.a == hk1Var.a && this.b == hk1Var.b && this.c == hk1Var.c && Objects.equals(this.d, hk1Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int b = (((sye.b(this.b) + ((sye.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        a26 a26Var = this.d;
        if (a26Var != null) {
            i = a26Var.hashCode();
        } else {
            i = 0;
        }
        return b + i;
    }

    public final String toString() {
        Object valueOf;
        String n;
        String str;
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        if (j == -9223372036854775807L) {
            valueOf = "UNSET";
        } else {
            valueOf = Long.valueOf(j);
        }
        sb.append(valueOf);
        long j2 = this.b;
        String str2 = "";
        if (j2 == -9223372036854775807L) {
            n = "";
        } else {
            n = sw6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        a26 a26Var = this.d;
        if (a26Var != null) {
            str2 = ", title=" + a26Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(pw6 pw6Var) {
    }
}
