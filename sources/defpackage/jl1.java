package defpackage;

import j$.util.Objects;
public final class jl1 implements hl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final v56 d;

    public jl1(long j, long j2, boolean z, v56 v56Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        wyh.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = v56Var;
    }

    @Override
    public final et4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jl1.class == obj.getClass()) {
                jl1 jl1Var = (jl1) obj;
                if (this.a == jl1Var.a && this.b == jl1Var.b && this.c == jl1Var.c && Objects.equals(this.d, jl1Var.d)) {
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
        int b = (((yuh.b(this.b) + ((yuh.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        v56 v56Var = this.d;
        if (v56Var != null) {
            i = v56Var.hashCode();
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
            n = zt6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        v56 v56Var = this.d;
        if (v56Var != null) {
            str2 = ", title=" + v56Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(a17 a17Var) {
    }
}
