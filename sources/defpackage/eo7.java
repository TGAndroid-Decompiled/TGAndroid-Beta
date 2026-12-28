package defpackage;

import j$.util.Objects;
public final class eo7 implements hm7 {
    public final float a;
    public final do7 b;
    public final do7 c;

    public eo7(float f, do7 do7Var, do7 do7Var2) {
        this.a = f;
        this.b = do7Var;
        this.c = do7Var2;
    }

    @Override
    public final dt4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eo7)) {
            return false;
        }
        eo7 eo7Var = (eo7) obj;
        if (Float.compare(this.a, eo7Var.a) != 0 || !Objects.equals(this.b, eo7Var.b) || !Objects.equals(this.c, eo7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        do7 do7Var = this.b;
        if (do7Var != null) {
            i = do7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        do7 do7Var2 = this.c;
        if (do7Var2 != null) {
            i2 = do7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(tz6 tz6Var) {
    }
}
