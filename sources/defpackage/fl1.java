package defpackage;

import j$.util.Objects;
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final l56 d;

    public fl1(long j, long j2, boolean z, l56 l56Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        m7f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = l56Var;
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
            if (obj != null && fl1.class == obj.getClass()) {
                fl1 fl1Var = (fl1) obj;
                if (this.a == fl1Var.a && this.b == fl1Var.b && this.c == fl1Var.c && Objects.equals(this.d, fl1Var.d)) {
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
        int b = (((f4f.b(this.b) + ((f4f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        l56 l56Var = this.d;
        if (l56Var != null) {
            i = l56Var.hashCode();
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
            n = e37.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        l56 l56Var = this.d;
        if (l56Var != null) {
            str2 = ", title=" + l56Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(rz6 rz6Var) {
    }
}
