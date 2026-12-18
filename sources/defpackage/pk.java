package defpackage;

import j$.util.Objects;
public final class pk {
    public final long a;
    public final uac b;
    public final int c;
    public final sb7 d;
    public final long e;
    public final uac f;
    public final int g;
    public final sb7 h;
    public final long i;
    public final long j;

    public pk(long j, uac uacVar, int i, sb7 sb7Var, long j2, uac uacVar2, int i2, sb7 sb7Var2, long j3, long j4) {
        this.a = j;
        this.b = uacVar;
        this.c = i;
        this.d = sb7Var;
        this.e = j2;
        this.f = uacVar2;
        this.g = i2;
        this.h = sb7Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pk.class == obj.getClass()) {
                pk pkVar = (pk) obj;
                if (this.a == pkVar.a && this.c == pkVar.c && this.e == pkVar.e && this.g == pkVar.g && this.i == pkVar.i && this.j == pkVar.j && this.b.equals(pkVar.b) && Objects.equals(this.d, pkVar.d) && Objects.equals(this.f, pkVar.f) && Objects.equals(this.h, pkVar.h)) {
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
