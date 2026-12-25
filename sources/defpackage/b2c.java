package defpackage;
public final class b2c {
    public static final b2c e = new b2c(false, new y1c(Integer.MIN_VALUE, -2147483647), e2c.a0, 0.0f);
    public final boolean a;
    public final y1c b;
    public final q1c c;
    public final float d;

    public b2c(boolean z, y1c y1cVar, q1c q1cVar, float f) {
        this.a = z;
        this.b = y1cVar;
        this.c = q1cVar;
        this.d = f;
    }

    public final q1c a(boolean z) {
        q1c q1cVar = e2c.a0;
        q1c q1cVar2 = this.c;
        if (q1cVar2 != q1cVar) {
            return q1cVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return e2c.b0;
            }
            return e2c.c0;
        }
        return e2c.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b2c.class == obj.getClass()) {
                b2c b2cVar = (b2c) obj;
                if (this.c.equals(b2cVar.c) && this.b.equals(b2cVar.b)) {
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
