package defpackage;

import j$.util.Objects;
public final class dl7 implements gj7 {
    public final float a;
    public final cl7 b;
    public final cl7 c;

    public dl7(float f, cl7 cl7Var, cl7 cl7Var2) {
        this.a = f;
        this.b = cl7Var;
        this.c = cl7Var2;
    }

    @Override
    public final qq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dl7)) {
            return false;
        }
        dl7 dl7Var = (dl7) obj;
        if (Float.compare(this.a, dl7Var.a) != 0 || !Objects.equals(this.b, dl7Var.b) || !Objects.equals(this.c, dl7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        cl7 cl7Var = this.b;
        if (cl7Var != null) {
            i = cl7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        cl7 cl7Var2 = this.c;
        if (cl7Var2 != null) {
            i2 = cl7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(cx6 cx6Var) {
    }
}
