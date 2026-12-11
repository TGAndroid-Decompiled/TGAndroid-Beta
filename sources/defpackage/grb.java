package defpackage;
public final class grb {
    public static final grb e = new grb(false, new drb(Integer.MIN_VALUE, -2147483647), jrb.U, 0.0f);
    public final boolean a;
    public final drb b;
    public final vqb c;
    public final float d;

    public grb(boolean z, drb drbVar, vqb vqbVar, float f) {
        this.a = z;
        this.b = drbVar;
        this.c = vqbVar;
        this.d = f;
    }

    public final vqb a(boolean z) {
        vqb vqbVar = jrb.U;
        vqb vqbVar2 = this.c;
        if (vqbVar2 != vqbVar) {
            return vqbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return jrb.V;
            }
            return jrb.W;
        }
        return jrb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && grb.class == obj.getClass()) {
                grb grbVar = (grb) obj;
                if (this.c.equals(grbVar.c) && this.b.equals(grbVar.b)) {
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
