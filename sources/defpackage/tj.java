package defpackage;

import j$.util.Objects;
public final class tj {
    public final long a;
    public final qub b;
    public final int c;
    public final z07 d;
    public final long e;
    public final qub f;
    public final int g;
    public final z07 h;
    public final long i;
    public final long j;

    public tj(long j, qub qubVar, int i, z07 z07Var, long j2, qub qubVar2, int i2, z07 z07Var2, long j3, long j4) {
        this.a = j;
        this.b = qubVar;
        this.c = i;
        this.d = z07Var;
        this.e = j2;
        this.f = qubVar2;
        this.g = i2;
        this.h = z07Var2;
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
