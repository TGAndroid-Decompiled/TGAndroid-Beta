package defpackage;

import j$.util.Objects;
public final class fl1 implements dl1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final i56 d;

    public fl1(long j, long j2, boolean z, i56 i56Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        a7f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = i56Var;
    }

    @Override
    public final fs4 a() {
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
        int b = (((t3f.b(this.b) + ((t3f.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        i56 i56Var = this.d;
        if (i56Var != null) {
            i = i56Var.hashCode();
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
            n = a37.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        i56 i56Var = this.d;
        if (i56Var != null) {
            str2 = ", title=" + i56Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(nz6 nz6Var) {
    }
}
