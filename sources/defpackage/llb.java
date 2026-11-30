package defpackage;
public final class llb {
    public static final llb e = new llb(false, new ilb(Integer.MIN_VALUE, -2147483647), olb.U, 0.0f);
    public final boolean a;
    public final ilb b;
    public final alb c;
    public final float d;

    public llb(boolean z, ilb ilbVar, alb albVar, float f) {
        this.a = z;
        this.b = ilbVar;
        this.c = albVar;
        this.d = f;
    }

    public final alb a(boolean z) {
        alb albVar = olb.U;
        alb albVar2 = this.c;
        if (albVar2 != albVar) {
            return albVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return olb.V;
            }
            return olb.W;
        }
        return olb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && llb.class == obj.getClass()) {
                llb llbVar = (llb) obj;
                if (this.c.equals(llbVar.c) && this.b.equals(llbVar.b)) {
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
