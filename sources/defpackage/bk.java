package defpackage;

import j$.util.Objects;
public final class bk {
    public final long a;
    public final xxb b;
    public final int c;
    public final s37 d;
    public final long e;
    public final xxb f;
    public final int g;
    public final s37 h;
    public final long i;
    public final long j;

    public bk(long j, xxb xxbVar, int i, s37 s37Var, long j2, xxb xxbVar2, int i2, s37 s37Var2, long j3, long j4) {
        this.a = j;
        this.b = xxbVar;
        this.c = i;
        this.d = s37Var;
        this.e = j2;
        this.f = xxbVar2;
        this.g = i2;
        this.h = s37Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bk.class == obj.getClass()) {
                bk bkVar = (bk) obj;
                if (this.a == bkVar.a && this.c == bkVar.c && this.e == bkVar.e && this.g == bkVar.g && this.i == bkVar.i && this.j == bkVar.j && this.b.equals(bkVar.b) && Objects.equals(this.d, bkVar.d) && Objects.equals(this.f, bkVar.f) && Objects.equals(this.h, bkVar.h)) {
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
