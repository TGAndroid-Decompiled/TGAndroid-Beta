package defpackage;
public final class tmb {
    public static final tmb e = new tmb(false, new qmb(Integer.MIN_VALUE, -2147483647), wmb.U, 0.0f);
    public final boolean a;
    public final qmb b;
    public final imb c;
    public final float d;

    public tmb(boolean z, qmb qmbVar, imb imbVar, float f) {
        this.a = z;
        this.b = qmbVar;
        this.c = imbVar;
        this.d = f;
    }

    public final imb a(boolean z) {
        imb imbVar = wmb.U;
        imb imbVar2 = this.c;
        if (imbVar2 != imbVar) {
            return imbVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return wmb.V;
            }
            return wmb.W;
        }
        return wmb.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tmb.class == obj.getClass()) {
                tmb tmbVar = (tmb) obj;
                if (this.c.equals(tmbVar.c) && this.b.equals(tmbVar.b)) {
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
