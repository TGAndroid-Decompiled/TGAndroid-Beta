package defpackage;
public final class tob {
    public static final tob e = new tob(false, new qob(Integer.MIN_VALUE, -2147483647), wob.U, 0.0f);
    public final boolean a;
    public final qob b;
    public final iob c;
    public final float d;

    public tob(boolean z, qob qobVar, iob iobVar, float f) {
        this.a = z;
        this.b = qobVar;
        this.c = iobVar;
        this.d = f;
    }

    public final iob a(boolean z) {
        iob iobVar = wob.U;
        iob iobVar2 = this.c;
        if (iobVar2 != iobVar) {
            return iobVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return wob.V;
            }
            return wob.W;
        }
        return wob.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tob.class == obj.getClass()) {
                tob tobVar = (tob) obj;
                if (this.c.equals(tobVar.c) && this.b.equals(tobVar.b)) {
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
