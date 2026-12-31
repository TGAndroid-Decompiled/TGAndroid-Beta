package defpackage;
public final class dqe {
    public static final dqe e = new dqe(false, new aqe(Integer.MIN_VALUE, -2147483647), fqe.a0, 0.0f);
    public final boolean a;
    public final aqe b;
    public final spe c;
    public final float d;

    public dqe(boolean z, aqe aqeVar, spe speVar, float f) {
        this.a = z;
        this.b = aqeVar;
        this.c = speVar;
        this.d = f;
    }

    public final spe a(boolean z) {
        spe speVar = fqe.a0;
        spe speVar2 = this.c;
        if (speVar2 != speVar) {
            return speVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return fqe.b0;
            }
            return fqe.c0;
        }
        return fqe.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dqe.class == obj.getClass()) {
                dqe dqeVar = (dqe) obj;
                if (this.c.equals(dqeVar.c) && this.b.equals(dqeVar.b)) {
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
