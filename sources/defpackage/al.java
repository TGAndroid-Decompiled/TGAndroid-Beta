package defpackage;

import j$.util.Objects;
public final class al {
    public final long a;
    public final cne b;
    public final int c;
    public final a67 d;
    public final long e;
    public final cne f;
    public final int g;
    public final a67 h;
    public final long i;
    public final long j;

    public al(long j, cne cneVar, int i, a67 a67Var, long j2, cne cneVar2, int i2, a67 a67Var2, long j3, long j4) {
        this.a = j;
        this.b = cneVar;
        this.c = i;
        this.d = a67Var;
        this.e = j2;
        this.f = cneVar2;
        this.g = i2;
        this.h = a67Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && al.class == obj.getClass()) {
                al alVar = (al) obj;
                if (this.a == alVar.a && this.c == alVar.c && this.e == alVar.e && this.g == alVar.g && this.i == alVar.i && this.j == alVar.j && this.b.equals(alVar.b) && Objects.equals(this.d, alVar.d) && Objects.equals(this.f, alVar.f) && Objects.equals(this.h, alVar.h)) {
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
