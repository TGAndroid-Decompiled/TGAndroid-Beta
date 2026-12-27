package defpackage;
public final class mmd {
    public static final mmd e = new mmd(false, new jmd(Integer.MIN_VALUE, -2147483647), pmd.a0, 0.0f);
    public final boolean a;
    public final jmd b;
    public final bmd c;
    public final float d;

    public mmd(boolean z, jmd jmdVar, bmd bmdVar, float f) {
        this.a = z;
        this.b = jmdVar;
        this.c = bmdVar;
        this.d = f;
    }

    public final bmd a(boolean z) {
        bmd bmdVar = pmd.a0;
        bmd bmdVar2 = this.c;
        if (bmdVar2 != bmdVar) {
            return bmdVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return pmd.b0;
            }
            return pmd.c0;
        }
        return pmd.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mmd.class == obj.getClass()) {
                mmd mmdVar = (mmd) obj;
                if (this.c.equals(mmdVar.c) && this.b.equals(mmdVar.b)) {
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
