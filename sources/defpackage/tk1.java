package defpackage;

import j$.util.Objects;
public final class tk1 implements rk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final u06 d;

    public tk1(long j, long j2, boolean z, u06 u06Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        kze.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = u06Var;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tk1.class == obj.getClass()) {
                tk1 tk1Var = (tk1) obj;
                if (this.a == tk1Var.a && this.b == tk1Var.b && this.c == tk1Var.c && Objects.equals(this.d, tk1Var.d)) {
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
        int b = (((dwe.b(this.b) + ((dwe.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        u06 u06Var = this.d;
        if (u06Var != null) {
            i = u06Var.hashCode();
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
            n = ow6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        u06 u06Var = this.d;
        if (u06Var != null) {
            str2 = ", title=" + u06Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(jv6 jv6Var) {
    }
}
