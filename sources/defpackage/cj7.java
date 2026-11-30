package defpackage;

import j$.util.Objects;
public final class cj7 implements ah7 {
    public final float a;
    public final bj7 b;
    public final bj7 c;

    public cj7(float f, bj7 bj7Var, bj7 bj7Var2) {
        this.a = f;
        this.b = bj7Var;
        this.c = bj7Var2;
    }

    @Override
    public final ip4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cj7)) {
            return false;
        }
        cj7 cj7Var = (cj7) obj;
        if (Float.compare(this.a, cj7Var.a) != 0 || !Objects.equals(this.b, cj7Var.b) || !Objects.equals(this.c, cj7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        bj7 bj7Var = this.b;
        if (bj7Var != null) {
            i = bj7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        bj7 bj7Var2 = this.c;
        if (bj7Var2 != null) {
            i2 = bj7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(pu6 pu6Var) {
    }
}
