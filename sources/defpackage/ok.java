package defpackage;

import j$.util.Objects;
public final class ok {
    public final long a;
    public final o0c b;
    public final int c;
    public final n57 d;
    public final long e;
    public final o0c f;
    public final int g;
    public final n57 h;
    public final long i;
    public final long j;

    public ok(long j, o0c o0cVar, int i, n57 n57Var, long j2, o0c o0cVar2, int i2, n57 n57Var2, long j3, long j4) {
        this.a = j;
        this.b = o0cVar;
        this.c = i;
        this.d = n57Var;
        this.e = j2;
        this.f = o0cVar2;
        this.g = i2;
        this.h = n57Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ok.class == obj.getClass()) {
                ok okVar = (ok) obj;
                if (this.a == okVar.a && this.c == okVar.c && this.e == okVar.e && this.g == okVar.g && this.i == okVar.i && this.j == okVar.j && this.b.equals(okVar.b) && Objects.equals(this.d, okVar.d) && Objects.equals(this.f, okVar.f) && Objects.equals(this.h, okVar.h)) {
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
