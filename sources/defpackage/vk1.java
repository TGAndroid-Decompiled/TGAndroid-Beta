package defpackage;

import j$.util.Objects;
public final class vk1 implements tk1 {
    public final long a;
    public final long b;
    public final boolean c;
    public final v26 d;

    public vk1(long j, long j2, boolean z, v26 v26Var) {
        boolean z2;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L && j > j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        v2f.f(z2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = v26Var;
    }

    @Override
    public final er4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vk1.class == obj.getClass()) {
                vk1 vk1Var = (vk1) obj;
                if (this.a == vk1Var.a && this.b == vk1Var.b && this.c == vk1Var.c && Objects.equals(this.d, vk1Var.d)) {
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
        int b = (((qze.b(this.b) + ((qze.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        v26 v26Var = this.d;
        if (v26Var != null) {
            i = v26Var.hashCode();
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
            n = x07.n(j2, ", endTimeMs=");
        }
        sb.append(n);
        if (!this.c) {
            str = "";
        } else {
            str = ", hidden";
        }
        sb.append(str);
        v26 v26Var = this.d;
        if (v26Var != null) {
            str2 = ", title=" + v26Var;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override
    public final void b(jx6 jx6Var) {
    }
}
