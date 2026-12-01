package defpackage;

import j$.util.Objects;
public final class tj {
    public final long a;
    public final cxb b;
    public final int c;
    public final z27 d;
    public final long e;
    public final cxb f;
    public final int g;
    public final z27 h;
    public final long i;
    public final long j;

    public tj(long j, cxb cxbVar, int i, z27 z27Var, long j2, cxb cxbVar2, int i2, z27 z27Var2, long j3, long j4) {
        this.a = j;
        this.b = cxbVar;
        this.c = i;
        this.d = z27Var;
        this.e = j2;
        this.f = cxbVar2;
        this.g = i2;
        this.h = z27Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tj.class == obj.getClass()) {
                tj tjVar = (tj) obj;
                if (this.a == tjVar.a && this.c == tjVar.c && this.e == tjVar.e && this.g == tjVar.g && this.i == tjVar.i && this.j == tjVar.j && this.b.equals(tjVar.b) && Objects.equals(this.d, tjVar.d) && Objects.equals(this.f, tjVar.f) && Objects.equals(this.h, tjVar.h)) {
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
