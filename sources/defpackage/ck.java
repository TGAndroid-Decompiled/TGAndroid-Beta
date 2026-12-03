package defpackage;

import j$.util.Objects;
public final class ck {
    public final long a;
    public final wxb b;
    public final int c;
    public final t37 d;
    public final long e;
    public final wxb f;
    public final int g;
    public final t37 h;
    public final long i;
    public final long j;

    public ck(long j, wxb wxbVar, int i, t37 t37Var, long j2, wxb wxbVar2, int i2, t37 t37Var2, long j3, long j4) {
        this.a = j;
        this.b = wxbVar;
        this.c = i;
        this.d = t37Var;
        this.e = j2;
        this.f = wxbVar2;
        this.g = i2;
        this.h = t37Var2;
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
