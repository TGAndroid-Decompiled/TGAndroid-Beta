package defpackage;
public final class g1c {
    public static final g1c e = new g1c(false, new d1c(Integer.MIN_VALUE, -2147483647), j1c.a0, 0.0f);
    public final boolean a;
    public final d1c b;
    public final v0c c;
    public final float d;

    public g1c(boolean z, d1c d1cVar, v0c v0cVar, float f) {
        this.a = z;
        this.b = d1cVar;
        this.c = v0cVar;
        this.d = f;
    }

    public final v0c a(boolean z) {
        v0c v0cVar = j1c.a0;
        v0c v0cVar2 = this.c;
        if (v0cVar2 != v0cVar) {
            return v0cVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return j1c.b0;
            }
            return j1c.c0;
        }
        return j1c.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g1c.class == obj.getClass()) {
                g1c g1cVar = (g1c) obj;
                if (this.c.equals(g1cVar.c) && this.b.equals(g1cVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
