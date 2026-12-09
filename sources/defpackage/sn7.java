package defpackage;

import j$.util.Objects;
public final class sn7 implements vl7 {
    public final float a;
    public final rn7 b;
    public final rn7 c;

    public sn7(float f, rn7 rn7Var, rn7 rn7Var2) {
        this.a = f;
        this.b = rn7Var;
        this.c = rn7Var2;
    }

    @Override
    public final ur4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sn7)) {
            return false;
        }
        sn7 sn7Var = (sn7) obj;
        if (Float.compare(this.a, sn7Var.a) != 0 || !Objects.equals(this.b, sn7Var.b) || !Objects.equals(this.c, sn7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        rn7 rn7Var = this.b;
        if (rn7Var != null) {
            i = rn7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        rn7 rn7Var2 = this.c;
        if (rn7Var2 != null) {
            i2 = rn7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(ez6 ez6Var) {
    }
}
