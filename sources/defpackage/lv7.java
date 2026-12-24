package defpackage;

import j$.util.Objects;
public final class lv7 implements ot7 {
    public final float a;
    public final kv7 b;
    public final kv7 c;

    public lv7(float f, kv7 kv7Var, kv7 kv7Var2) {
        this.a = f;
        this.b = kv7Var;
        this.c = kv7Var2;
    }

    @Override
    public final ix4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lv7)) {
            return false;
        }
        lv7 lv7Var = (lv7) obj;
        if (Float.compare(this.a, lv7Var.a) != 0 || !Objects.equals(this.b, lv7Var.b) || !Objects.equals(this.c, lv7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        kv7 kv7Var = this.b;
        if (kv7Var != null) {
            i = kv7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        kv7 kv7Var2 = this.c;
        if (kv7Var2 != null) {
            i2 = kv7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(y67 y67Var) {
    }
}
