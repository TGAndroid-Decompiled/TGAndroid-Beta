package defpackage;

import j$.util.Objects;
public final class bm1 implements zl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final sa6 d;

    public bm1(long j, long j2, boolean z, sa6 sa6Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        nif.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sa6Var;
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bm1.class == obj.getClass()) {
                bm1 bm1Var = (bm1) obj;
                if (this.a == bm1Var.a && this.b == bm1Var.b && this.c == bm1Var.c && Objects.equals(this.d, bm1Var.d)) {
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
        int b = (((tef.b(this.b) + ((tef.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        sa6 sa6Var = this.d;
        if (sa6Var != null) {
            i = sa6Var.hashCode();
        } else {
            i = 0;
        }
        return b + i;
    }

    public final String toString() {
        Object valueOf;
        String l;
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
            l = "";
        } else {
            l = ny6.l(j2, ", endTimeMs=");
        }
        sb.append(l);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        sa6 sa6Var = this.d;
        if (sa6Var != null) {
            str2 = ", title=" + sa6Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
