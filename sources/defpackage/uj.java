package defpackage;

import j$.util.Objects;
public final class uj {
    public final long a;
    public final xvb b;
    public final int c;
    public final a27 d;
    public final long e;
    public final xvb f;
    public final int g;
    public final a27 h;
    public final long i;
    public final long j;

    public uj(long j, xvb xvbVar, int i, a27 a27Var, long j2, xvb xvbVar2, int i2, a27 a27Var2, long j3, long j4) {
        this.a = j;
        this.b = xvbVar;
        this.c = i;
        this.d = a27Var;
        this.e = j2;
        this.f = xvbVar2;
        this.g = i2;
        this.h = a27Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uj.class == obj.getClass()) {
                uj ujVar = (uj) obj;
                if (this.a == ujVar.a && this.c == ujVar.c && this.e == ujVar.e && this.g == ujVar.g && this.i == ujVar.i && this.j == ujVar.j && this.b.equals(ujVar.b) && Objects.equals(this.d, ujVar.d) && Objects.equals(this.f, ujVar.f) && Objects.equals(this.h, ujVar.h)) {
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
