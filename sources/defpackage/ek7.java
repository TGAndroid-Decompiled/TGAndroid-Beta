package defpackage;

import j$.util.Objects;
public final class ek7 implements di7 {
    public final float a;
    public final dk7 b;
    public final dk7 c;

    public ek7(float f, dk7 dk7Var, dk7 dk7Var2) {
        this.a = f;
        this.b = dk7Var;
        this.c = dk7Var2;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ek7)) {
            return false;
        }
        ek7 ek7Var = (ek7) obj;
        if (Float.compare(this.a, ek7Var.a) != 0 || !Objects.equals(this.b, ek7Var.b) || !Objects.equals(this.c, ek7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        dk7 dk7Var = this.b;
        if (dk7Var != null) {
            i = dk7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        dk7 dk7Var2 = this.c;
        if (dk7Var2 != null) {
            i2 = dk7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(rv6 rv6Var) {
    }
}
