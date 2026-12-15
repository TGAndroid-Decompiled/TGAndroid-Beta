package defpackage;
public final class ctb {
    public static final ctb e = new ctb(false, new zsb(Integer.MIN_VALUE, -2147483647), ftb.U, 0.0f);
    public final boolean a;
    public final zsb b;
    public final rsb c;
    public final float d;

    public ctb(boolean z, zsb zsbVar, rsb rsbVar, float f) {
        this.a = z;
        this.b = zsbVar;
        this.c = rsbVar;
        this.d = f;
    }

    public final rsb a(boolean z) {
        rsb rsbVar = ftb.U;
        rsb rsbVar2 = this.c;
        if (rsbVar2 != rsbVar) {
            return rsbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return ftb.V;
            }
            return ftb.W;
        }
        return ftb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ctb.class == obj.getClass()) {
                ctb ctbVar = (ctb) obj;
                if (this.c.equals(ctbVar.c) && this.b.equals(ctbVar.b)) {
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
