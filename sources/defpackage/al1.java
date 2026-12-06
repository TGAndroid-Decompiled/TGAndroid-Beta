package defpackage;

import j$.util.Objects;
public final class al1 implements yk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final j36 d;

    public al1(long j, long j2, boolean z, j36 j36Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        u4f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = j36Var;
    }

    @Override
    public final or4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && al1.class == obj.getClass()) {
                al1 al1Var = (al1) obj;
                if (this.a == al1Var.a && this.b == al1Var.b && this.c == al1Var.c && Objects.equals(this.d, al1Var.d)) {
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
        int b = (((l1f.b(this.b) + ((l1f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        j36 j36Var = this.d;
        if (j36Var != null) {
            i = j36Var.hashCode();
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
            n = ez6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        j36 j36Var = this.d;
        if (j36Var != null) {
            str2 = ", title=" + j36Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(zx6 zx6Var) {
    }
}
