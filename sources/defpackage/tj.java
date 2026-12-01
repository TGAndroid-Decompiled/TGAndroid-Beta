package defpackage;

import j$.util.Objects;
public final class tj {
    public final long a;
    public final zwb b;
    public final int c;
    public final y27 d;
    public final long e;
    public final zwb f;
    public final int g;
    public final y27 h;
    public final long i;
    public final long j;

    public tj(long j, zwb zwbVar, int i, y27 y27Var, long j2, zwb zwbVar2, int i2, y27 y27Var2, long j3, long j4) {
        this.a = j;
        this.b = zwbVar;
        this.c = i;
        this.d = y27Var;
        this.e = j2;
        this.f = zwbVar2;
        this.g = i2;
        this.h = y27Var2;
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
