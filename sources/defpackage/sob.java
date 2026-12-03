package defpackage;
public final class sob {
    public static final sob e = new sob(false, new pob(Integer.MIN_VALUE, -2147483647), vob.U, 0.0f);
    public final boolean a;
    public final pob b;
    public final hob c;
    public final float d;

    public sob(boolean z, pob pobVar, hob hobVar, float f) {
        this.a = z;
        this.b = pobVar;
        this.c = hobVar;
        this.d = f;
    }

    public final hob a(boolean z) {
        hob hobVar = vob.U;
        hob hobVar2 = this.c;
        if (hobVar2 != hobVar) {
            return hobVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return vob.V;
            }
            return vob.W;
        }
        return vob.a0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sob.class == obj.getClass()) {
                sob sobVar = (sob) obj;
                if (this.c.equals(sobVar.c) && this.b.equals(sobVar.b)) {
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
