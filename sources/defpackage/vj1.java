package defpackage;

import j$.util.Objects;
public final class vj1 implements tj1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final c16 d;

    public vj1(long j, long j2, boolean z, c16 c16Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        u0f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = c16Var;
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
            if (obj != null && vj1.class == obj.getClass()) {
                vj1 vj1Var = (vj1) obj;
                if (this.a == vj1Var.a && this.b == vj1Var.b && this.c == vj1Var.c && Objects.equals(this.d, vj1Var.d)) {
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
        int b = (((pxe.b(this.b) + ((pxe.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        c16 c16Var = this.d;
        if (c16Var != null) {
            i = c16Var.hashCode();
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
            n = uv6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        c16 c16Var = this.d;
        if (c16Var != null) {
            str2 = ", title=" + c16Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(rv6 rv6Var) {
    }
}
