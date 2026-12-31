package defpackage;

import j$.util.Objects;
public final class qk1 implements ok1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final k26 d;

    public qk1(long j, long j2, boolean z, k26 k26Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        a7i.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = k26Var;
    }

    @Override
    public final qq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qk1.class == obj.getClass()) {
                qk1 qk1Var = (qk1) obj;
                if (this.a == qk1Var.a && this.b == qk1Var.b && this.c == qk1Var.c && Objects.equals(this.d, qk1Var.d)) {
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
        int h = (((of4.h(this.b) + ((of4.h(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        k26 k26Var = this.d;
        if (k26Var != null) {
            i = k26Var.hashCode();
        } else {
            i = 0;
        }
        return h + i;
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
            n = zo6.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        k26 k26Var = this.d;
        if (k26Var != null) {
            str2 = ", title=" + k26Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(cx6 cx6Var) {
    }
}
