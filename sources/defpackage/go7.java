package defpackage;

import j$.util.Objects;
public final class go7 implements jm7 {
    public final float a;
    public final fo7 b;
    public final fo7 c;

    public go7(float f, fo7 fo7Var, fo7 fo7Var2) {
        this.a = f;
        this.b = fo7Var;
        this.c = fo7Var2;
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
        if (!(obj instanceof go7)) {
            return false;
        }
        go7 go7Var = (go7) obj;
        if (Float.compare(this.a, go7Var.a) != 0 || !Objects.equals(this.b, go7Var.b) || !Objects.equals(this.c, go7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        fo7 fo7Var = this.b;
        if (fo7Var != null) {
            i = fo7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        fo7 fo7Var2 = this.c;
        if (fo7Var2 != null) {
            i2 = fo7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(rz6 rz6Var) {
    }
}
