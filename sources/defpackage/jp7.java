package defpackage;

import j$.util.Objects;
public final class jp7 implements mn7 {
    public final float a;
    public final ip7 b;
    public final ip7 c;

    public jp7(float f, ip7 ip7Var, ip7 ip7Var2) {
        this.a = f;
        this.b = ip7Var;
        this.c = ip7Var2;
    }

    @Override
    public final et4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jp7)) {
            return false;
        }
        jp7 jp7Var = (jp7) obj;
        if (Float.compare(this.a, jp7Var.a) != 0 || !Objects.equals(this.b, jp7Var.b) || !Objects.equals(this.c, jp7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        ip7 ip7Var = this.b;
        if (ip7Var != null) {
            i = ip7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        ip7 ip7Var2 = this.c;
        if (ip7Var2 != null) {
            i2 = ip7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(a17 a17Var) {
    }
}
