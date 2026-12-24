package defpackage;
public final class lvb {
    public static final lvb e = new lvb(false, new ivb(Integer.MIN_VALUE, -2147483647), ovb.U, 0.0f);
    public final boolean a;
    public final ivb b;
    public final avb c;
    public final float d;

    public lvb(boolean z, ivb ivbVar, avb avbVar, float f) {
        this.a = z;
        this.b = ivbVar;
        this.c = avbVar;
        this.d = f;
    }

    public final avb a(boolean z) {
        avb avbVar = ovb.U;
        avb avbVar2 = this.c;
        if (avbVar2 != avbVar) {
            return avbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return ovb.V;
            }
            return ovb.W;
        }
        return ovb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lvb.class == obj.getClass()) {
                lvb lvbVar = (lvb) obj;
                if (this.c.equals(lvbVar.c) && this.b.equals(lvbVar.b)) {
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
