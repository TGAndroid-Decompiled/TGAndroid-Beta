package defpackage;

import j$.util.Objects;
public final class gm7 implements jk7 {
    public final float a;
    public final fm7 b;
    public final fm7 c;

    public gm7(float f, fm7 fm7Var, fm7 fm7Var2) {
        this.a = f;
        this.b = fm7Var;
        this.c = fm7Var2;
    }

    @Override
    public final mr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gm7)) {
            return false;
        }
        gm7 gm7Var = (gm7) obj;
        if (Float.compare(this.a, gm7Var.a) != 0 || !Objects.equals(this.b, gm7Var.b) || !Objects.equals(this.c, gm7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        fm7 fm7Var = this.b;
        if (fm7Var != null) {
            i = fm7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        fm7 fm7Var2 = this.c;
        if (fm7Var2 != null) {
            i2 = fm7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(tx6 tx6Var) {
    }
}
