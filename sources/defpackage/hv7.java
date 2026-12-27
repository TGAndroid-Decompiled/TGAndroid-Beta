package defpackage;

import j$.util.Objects;
public final class hv7 implements kt7 {
    public final float a;
    public final gv7 b;
    public final gv7 c;

    public hv7(float f, gv7 gv7Var, gv7 gv7Var2) {
        this.a = f;
        this.b = gv7Var;
        this.c = gv7Var2;
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hv7)) {
            return false;
        }
        hv7 hv7Var = (hv7) obj;
        if (Float.compare(this.a, hv7Var.a) != 0 || !Objects.equals(this.b, hv7Var.b) || !Objects.equals(this.c, hv7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        gv7 gv7Var = this.b;
        if (gv7Var != null) {
            i = gv7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        gv7 gv7Var2 = this.c;
        if (gv7Var2 != null) {
            i2 = gv7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
