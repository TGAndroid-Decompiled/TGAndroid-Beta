package defpackage;
public final class ssb {
    public static final ssb e = new ssb(false, new psb(Integer.MIN_VALUE, -2147483647), vsb.U, 0.0f);
    public final boolean a;
    public final psb b;
    public final hsb c;
    public final float d;

    public ssb(boolean z, psb psbVar, hsb hsbVar, float f) {
        this.a = z;
        this.b = psbVar;
        this.c = hsbVar;
        this.d = f;
    }

    public final hsb a(boolean z) {
        hsb hsbVar = vsb.U;
        hsb hsbVar2 = this.c;
        if (hsbVar2 != hsbVar) {
            return hsbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return vsb.V;
            }
            return vsb.W;
        }
        return vsb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ssb.class == obj.getClass()) {
                ssb ssbVar = (ssb) obj;
                if (this.c.equals(ssbVar.c) && this.b.equals(ssbVar.b)) {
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
