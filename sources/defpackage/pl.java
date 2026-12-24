package defpackage;

import j$.util.Objects;
public final class pl {
    public final long a;
    public final wcc b;
    public final int c;
    public final fd7 d;
    public final long e;
    public final wcc f;
    public final int g;
    public final fd7 h;
    public final long i;
    public final long j;

    public pl(long j, wcc wccVar, int i, fd7 fd7Var, long j2, wcc wccVar2, int i2, fd7 fd7Var2, long j3, long j4) {
        this.a = j;
        this.b = wccVar;
        this.c = i;
        this.d = fd7Var;
        this.e = j2;
        this.f = wccVar2;
        this.g = i2;
        this.h = fd7Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pl.class == obj.getClass()) {
                pl plVar = (pl) obj;
                if (this.a == plVar.a && this.c == plVar.c && this.e == plVar.e && this.g == plVar.g && this.i == plVar.i && this.j == plVar.j && this.b.equals(plVar.b) && Objects.equals(this.d, plVar.d) && Objects.equals(this.f, plVar.f) && Objects.equals(this.h, plVar.h)) {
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
