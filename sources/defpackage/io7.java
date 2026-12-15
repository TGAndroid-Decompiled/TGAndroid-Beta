package defpackage;

import j$.util.Objects;
public final class io7 implements lm7 {
    public final float a;
    public final ho7 b;
    public final ho7 c;

    public io7(float f, ho7 ho7Var, ho7 ho7Var2) {
        this.a = f;
        this.b = ho7Var;
        this.c = ho7Var2;
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io7)) {
            return false;
        }
        io7 io7Var = (io7) obj;
        if (Float.compare(this.a, io7Var.a) != 0 || !Objects.equals(this.b, io7Var.b) || !Objects.equals(this.c, io7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        ho7 ho7Var = this.b;
        if (ho7Var != null) {
            i = ho7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        ho7 ho7Var2 = this.c;
        if (ho7Var2 != null) {
            i2 = ho7Var2.hashCode();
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
