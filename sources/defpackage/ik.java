package defpackage;

import j$.util.Objects;
public final class ik {
    public final long a;
    public final uzb b;
    public final int c;
    public final j47 d;
    public final long e;
    public final uzb f;
    public final int g;
    public final j47 h;
    public final long i;
    public final long j;

    public ik(long j, uzb uzbVar, int i, j47 j47Var, long j2, uzb uzbVar2, int i2, j47 j47Var2, long j3, long j4) {
        this.a = j;
        this.b = uzbVar;
        this.c = i;
        this.d = j47Var;
        this.e = j2;
        this.f = uzbVar2;
        this.g = i2;
        this.h = j47Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ik.class == obj.getClass()) {
                ik ikVar = (ik) obj;
                if (this.a == ikVar.a && this.c == ikVar.c && this.e == ikVar.e && this.g == ikVar.g && this.i == ikVar.i && this.j == ikVar.j && this.b.equals(ikVar.b) && Objects.equals(this.d, ikVar.d) && Objects.equals(this.f, ikVar.f) && Objects.equals(this.h, ikVar.h)) {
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
