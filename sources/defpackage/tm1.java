package defpackage;

import j$.util.Objects;
public final class tm1 implements rm1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final sb6 d;

    public tm1(long j, long j2, boolean z, sb6 sb6Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        i4h.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sb6Var;
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tm1.class == obj.getClass()) {
                tm1 tm1Var = (tm1) obj;
                if (this.a == tm1Var.a && this.b == tm1Var.b && this.c == tm1Var.c && Objects.equals(this.d, tm1Var.d)) {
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
        int b = (((q0h.b(this.b) + ((q0h.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        sb6 sb6Var = this.d;
        if (sb6Var != null) {
            i = sb6Var.hashCode();
        } else {
            i = 0;
        }
        return b + i;
    }

    public final String toString() {
        Object valueOf;
        String m;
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
            m = "";
        } else {
            m = qz6.m(j2, ", endTimeMs=");
        }
        sb.append(m);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        sb6 sb6Var = this.d;
        if (sb6Var != null) {
            str2 = ", title=" + sb6Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
