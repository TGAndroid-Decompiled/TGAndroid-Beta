package defpackage;

import j$.util.Objects;
public final class kp7 implements nn7 {
    public final float a;
    public final jp7 b;
    public final jp7 c;

    public kp7(float f, jp7 jp7Var, jp7 jp7Var2) {
        this.a = f;
        this.b = jp7Var;
        this.c = jp7Var2;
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
        if (!(obj instanceof kp7)) {
            return false;
        }
        kp7 kp7Var = (kp7) obj;
        if (Float.compare(this.a, kp7Var.a) != 0 || !Objects.equals(this.b, kp7Var.b) || !Objects.equals(this.c, kp7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        jp7 jp7Var = this.b;
        if (jp7Var != null) {
            i = jp7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        jp7 jp7Var2 = this.c;
        if (jp7Var2 != null) {
            i2 = jp7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(v07 v07Var) {
    }
}
