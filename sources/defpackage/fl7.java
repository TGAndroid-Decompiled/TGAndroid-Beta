package defpackage;

import j$.util.Objects;
public final class fl7 implements ej7 {
    public final float a;
    public final el7 b;
    public final el7 c;

    public fl7(float f, el7 el7Var, el7 el7Var2) {
        this.a = f;
        this.b = el7Var;
        this.c = el7Var2;
    }

    @Override
    public final jq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fl7)) {
            return false;
        }
        fl7 fl7Var = (fl7) obj;
        if (Float.compare(this.a, fl7Var.a) != 0 || !Objects.equals(this.b, fl7Var.b) || !Objects.equals(this.c, fl7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        el7 el7Var = this.b;
        if (el7Var != null) {
            i = el7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        el7 el7Var2 = this.c;
        if (el7Var2 != null) {
            i2 = el7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(ow6 ow6Var) {
    }
}
