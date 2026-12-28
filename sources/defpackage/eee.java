package defpackage;
public final class eee {
    public static final eee e = new eee(false, new bee(Integer.MIN_VALUE, -2147483647), gee.a0, 0.0f);
    public final boolean a;
    public final bee b;
    public final tde c;
    public final float d;

    public eee(boolean z, bee beeVar, tde tdeVar, float f) {
        this.a = z;
        this.b = beeVar;
        this.c = tdeVar;
        this.d = f;
    }

    public final tde a(boolean z) {
        tde tdeVar = gee.a0;
        tde tdeVar2 = this.c;
        if (tdeVar2 != tdeVar) {
            return tdeVar2;
        }
        if (this.d == 0.0f) {
            if (z) {
                return gee.b0;
            }
            return gee.c0;
        }
        return gee.d0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && eee.class == obj.getClass()) {
                eee eeeVar = (eee) obj;
                if (this.c.equals(eeeVar.c) && this.b.equals(eeeVar.b)) {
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
