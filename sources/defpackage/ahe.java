package defpackage;
public final class ahe {
    public static final ahe e = new ahe(false, new xge(Integer.MIN_VALUE, -2147483647), che.a0, 0.0f);
    public final boolean a;
    public final xge b;
    public final pge c;
    public final float d;

    public ahe(boolean z, xge xgeVar, pge pgeVar, float f) {
        this.a = z;
        this.b = xgeVar;
        this.c = pgeVar;
        this.d = f;
    }

    public final pge a(boolean z) {
        pge pgeVar = che.a0;
        pge pgeVar2 = this.c;
        if (pgeVar2 != pgeVar) {
            return pgeVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return che.b0;
            }
            return che.c0;
        }
        return che.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ahe.class == obj.getClass()) {
                ahe aheVar = (ahe) obj;
                if (this.c.equals(aheVar.c) && this.b.equals(aheVar.b)) {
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
