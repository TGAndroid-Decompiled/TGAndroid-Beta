package defpackage;
public final class h3c {
    public static final h3c e = new h3c(false, new e3c(Integer.MIN_VALUE, -2147483647), k3c.a0, 0.0f);
    public final boolean a;
    public final e3c b;
    public final w2c c;
    public final float d;

    public h3c(boolean z, e3c e3cVar, w2c w2cVar, float f) {
        this.a = z;
        this.b = e3cVar;
        this.c = w2cVar;
        this.d = f;
    }

    public final w2c a(boolean z) {
        w2c w2cVar = k3c.a0;
        w2c w2cVar2 = this.c;
        if (w2cVar2 != w2cVar) {
            return w2cVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return k3c.b0;
            }
            return k3c.c0;
        }
        return k3c.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h3c.class == obj.getClass()) {
                h3c h3cVar = (h3c) obj;
                if (this.c.equals(h3cVar.c) && this.b.equals(h3cVar.b)) {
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
