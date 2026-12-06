package defpackage;
public final class oqb {
    public static final oqb e = new oqb(false, new lqb(Integer.MIN_VALUE, -2147483647), rqb.U, 0.0f);
    public final boolean a;
    public final lqb b;
    public final dqb c;
    public final float d;

    public oqb(boolean z, lqb lqbVar, dqb dqbVar, float f) {
        this.a = z;
        this.b = lqbVar;
        this.c = dqbVar;
        this.d = f;
    }

    public final dqb a(boolean z) {
        dqb dqbVar = rqb.U;
        dqb dqbVar2 = this.c;
        if (dqbVar2 != dqbVar) {
            return dqbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return rqb.V;
            }
            return rqb.W;
        }
        return rqb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oqb.class == obj.getClass()) {
                oqb oqbVar = (oqb) obj;
                if (this.c.equals(oqbVar.c) && this.b.equals(oqbVar.b)) {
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
