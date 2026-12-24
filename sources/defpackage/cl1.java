package defpackage;

import j$.util.Objects;
public final class cl1 implements al1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final z56 d;

    public cl1(long j, long j2, boolean z, z56 z56Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        vaf.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = z56Var;
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cl1.class == obj.getClass()) {
                cl1 cl1Var = (cl1) obj;
                if (this.a == cl1Var.a && this.b == cl1Var.b && this.c == cl1Var.c && Objects.equals(this.d, cl1Var.d)) {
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
        int b = (((m7f.b(this.b) + ((m7f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        z56 z56Var = this.d;
        if (z56Var != null) {
            i = z56Var.hashCode();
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
            n = j47.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        z56 z56Var = this.d;
        if (z56Var != null) {
            str2 = ", title=" + z56Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(v07 v07Var) {
    }
}
