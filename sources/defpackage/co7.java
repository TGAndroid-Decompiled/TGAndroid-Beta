package defpackage;

import j$.util.Objects;
public final class co7 implements fm7 {
    public final float a;
    public final bo7 b;
    public final bo7 c;

    public co7(float f, bo7 bo7Var, bo7 bo7Var2) {
        this.a = f;
        this.b = bo7Var;
        this.c = bo7Var2;
    }

    @Override
    public final fs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof co7)) {
            return false;
        }
        co7 co7Var = (co7) obj;
        if (Float.compare(this.a, co7Var.a) != 0 || !Objects.equals(this.b, co7Var.b) || !Objects.equals(this.c, co7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        bo7 bo7Var = this.b;
        if (bo7Var != null) {
            i = bo7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        bo7 bo7Var2 = this.c;
        if (bo7Var2 != null) {
            i2 = bo7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(nz6 nz6Var) {
    }
}
