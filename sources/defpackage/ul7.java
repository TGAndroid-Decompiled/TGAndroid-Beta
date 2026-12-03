package defpackage;

import j$.util.Objects;
public final class ul7 implements xj7 {
    public final float a;
    public final tl7 b;
    public final tl7 c;

    public ul7(float f, tl7 tl7Var, tl7 tl7Var2) {
        this.a = f;
        this.b = tl7Var;
        this.c = tl7Var2;
    }

    @Override
    public final cr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ul7)) {
            return false;
        }
        ul7 ul7Var = (ul7) obj;
        if (Float.compare(this.a, ul7Var.a) != 0 || !Objects.equals(this.b, ul7Var.b) || !Objects.equals(this.c, ul7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        tl7 tl7Var = this.b;
        if (tl7Var != null) {
            i = tl7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        tl7 tl7Var2 = this.c;
        if (tl7Var2 != null) {
            i2 = tl7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(hx6 hx6Var) {
    }
}
