package defpackage;

import j$.util.Objects;
public final class fo7 implements im7 {
    public final float a;
    public final eo7 b;
    public final eo7 c;

    public fo7(float f, eo7 eo7Var, eo7 eo7Var2) {
        this.a = f;
        this.b = eo7Var;
        this.c = eo7Var2;
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fo7)) {
            return false;
        }
        fo7 fo7Var = (fo7) obj;
        if (Float.compare(this.a, fo7Var.a) != 0 || !Objects.equals(this.b, fo7Var.b) || !Objects.equals(this.c, fo7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        eo7 eo7Var = this.b;
        if (eo7Var != null) {
            i = eo7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        eo7 eo7Var2 = this.c;
        if (eo7Var2 != null) {
            i2 = eo7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(qz6 qz6Var) {
    }
}
