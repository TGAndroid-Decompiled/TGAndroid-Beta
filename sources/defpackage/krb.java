package defpackage;
public final class krb {
    public static final krb e = new krb(false, new hrb(Integer.MIN_VALUE, -2147483647), nrb.U, 0.0f);
    public final boolean a;
    public final hrb b;
    public final zqb c;
    public final float d;

    public krb(boolean z, hrb hrbVar, zqb zqbVar, float f) {
        this.a = z;
        this.b = hrbVar;
        this.c = zqbVar;
        this.d = f;
    }

    public final zqb a(boolean z) {
        zqb zqbVar = nrb.U;
        zqb zqbVar2 = this.c;
        if (zqbVar2 != zqbVar) {
            return zqbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return nrb.V;
            }
            return nrb.W;
        }
        return nrb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && krb.class == obj.getClass()) {
                krb krbVar = (krb) obj;
                if (this.c.equals(krbVar.c) && this.b.equals(krbVar.b)) {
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
