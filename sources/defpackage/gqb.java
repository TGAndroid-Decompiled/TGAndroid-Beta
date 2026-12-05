package defpackage;
public final class gqb {
    public static final gqb e = new gqb(false, new dqb(Integer.MIN_VALUE, -2147483647), jqb.U, 0.0f);
    public final boolean a;
    public final dqb b;
    public final vpb c;
    public final float d;

    public gqb(boolean z, dqb dqbVar, vpb vpbVar, float f) {
        this.a = z;
        this.b = dqbVar;
        this.c = vpbVar;
        this.d = f;
    }

    public final vpb a(boolean z) {
        vpb vpbVar = jqb.U;
        vpb vpbVar2 = this.c;
        if (vpbVar2 != vpbVar) {
            return vpbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return jqb.V;
            }
            return jqb.W;
        }
        return jqb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gqb.class == obj.getClass()) {
                gqb gqbVar = (gqb) obj;
                if (this.c.equals(gqbVar.c) && this.b.equals(gqbVar.b)) {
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
