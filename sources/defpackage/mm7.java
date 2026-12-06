package defpackage;

import j$.util.Objects;
public final class mm7 implements pk7 {
    public final float a;
    public final lm7 b;
    public final lm7 c;

    public mm7(float f, lm7 lm7Var, lm7 lm7Var2) {
        this.a = f;
        this.b = lm7Var;
        this.c = lm7Var2;
    }

    @Override
    public final or4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mm7)) {
            return false;
        }
        mm7 mm7Var = (mm7) obj;
        if (Float.compare(this.a, mm7Var.a) != 0 || !Objects.equals(this.b, mm7Var.b) || !Objects.equals(this.c, mm7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        lm7 lm7Var = this.b;
        if (lm7Var != null) {
            i = lm7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        lm7 lm7Var2 = this.c;
        if (lm7Var2 != null) {
            i2 = lm7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(zx6 zx6Var) {
    }
}
