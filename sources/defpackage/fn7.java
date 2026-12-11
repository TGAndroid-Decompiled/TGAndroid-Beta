package defpackage;

import j$.util.Objects;
public final class fn7 implements il7 {
    public final float a;
    public final en7 b;
    public final en7 c;

    public fn7(float f, en7 en7Var, en7 en7Var2) {
        this.a = f;
        this.b = en7Var;
        this.c = en7Var2;
    }

    @Override
    public final sr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fn7)) {
            return false;
        }
        fn7 fn7Var = (fn7) obj;
        if (Float.compare(this.a, fn7Var.a) != 0 || !Objects.equals(this.b, fn7Var.b) || !Objects.equals(this.c, fn7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        en7 en7Var = this.b;
        if (en7Var != null) {
            i = en7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        en7 en7Var2 = this.c;
        if (en7Var2 != null) {
            i2 = en7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(sy6 sy6Var) {
    }
}
