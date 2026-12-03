package defpackage;

import j$.util.Objects;
public final class vl7 implements yj7 {
    public final float a;
    public final ul7 b;
    public final ul7 c;

    public vl7(float f, ul7 ul7Var, ul7 ul7Var2) {
        this.a = f;
        this.b = ul7Var;
        this.c = ul7Var2;
    }

    @Override
    public final er4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vl7)) {
            return false;
        }
        vl7 vl7Var = (vl7) obj;
        if (Float.compare(this.a, vl7Var.a) != 0 || !Objects.equals(this.b, vl7Var.b) || !Objects.equals(this.c, vl7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        ul7 ul7Var = this.b;
        if (ul7Var != null) {
            i = ul7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        ul7 ul7Var2 = this.c;
        if (ul7Var2 != null) {
            i2 = ul7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(jx6 jx6Var) {
    }
}
