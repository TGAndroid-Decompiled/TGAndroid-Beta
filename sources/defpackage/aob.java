package defpackage;
public final class aob {
    public static final aob e = new aob(false, new xnb(Integer.MIN_VALUE, -2147483647), dob.U, 0.0f);
    public final boolean a;
    public final xnb b;
    public final pnb c;
    public final float d;

    public aob(boolean z, xnb xnbVar, pnb pnbVar, float f) {
        this.a = z;
        this.b = xnbVar;
        this.c = pnbVar;
        this.d = f;
    }

    public final pnb a(boolean z) {
        pnb pnbVar = dob.U;
        pnb pnbVar2 = this.c;
        if (pnbVar2 != pnbVar) {
            return pnbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return dob.V;
            }
            return dob.W;
        }
        return dob.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && aob.class == obj.getClass()) {
                aob aobVar = (aob) obj;
                if (this.c.equals(aobVar.c) && this.b.equals(aobVar.b)) {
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
