package defpackage;

import j$.util.Objects;
public final class ck {
    public final long a;
    public final nzb b;
    public final int c;
    public final d47 d;
    public final long e;
    public final nzb f;
    public final int g;
    public final d47 h;
    public final long i;
    public final long j;

    public ck(long j, nzb nzbVar, int i, d47 d47Var, long j2, nzb nzbVar2, int i2, d47 d47Var2, long j3, long j4) {
        this.a = j;
        this.b = nzbVar;
        this.c = i;
        this.d = d47Var;
        this.e = j2;
        this.f = nzbVar2;
        this.g = i2;
        this.h = d47Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ck.class == obj.getClass()) {
                ck ckVar = (ck) obj;
                if (this.a == ckVar.a && this.c == ckVar.c && this.e == ckVar.e && this.g == ckVar.g && this.i == ckVar.i && this.j == ckVar.j && this.b.equals(ckVar.b) && Objects.equals(this.d, ckVar.d) && Objects.equals(this.f, ckVar.f) && Objects.equals(this.h, ckVar.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
