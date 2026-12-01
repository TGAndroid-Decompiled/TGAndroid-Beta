package defpackage;

import j$.util.Objects;
public final class el7 implements dj7 {
    public final float a;
    public final dl7 b;
    public final dl7 c;

    public el7(float f, dl7 dl7Var, dl7 dl7Var2) {
        this.a = f;
        this.b = dl7Var;
        this.c = dl7Var2;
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
        if (!(obj instanceof el7)) {
            return false;
        }
        el7 el7Var = (el7) obj;
        if (Float.compare(this.a, el7Var.a) != 0 || !Objects.equals(this.b, el7Var.b) || !Objects.equals(this.c, el7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        dl7 dl7Var = this.b;
        if (dl7Var != null) {
            i = dl7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        dl7 dl7Var2 = this.c;
        if (dl7Var2 != null) {
            i2 = dl7Var2.hashCode();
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
