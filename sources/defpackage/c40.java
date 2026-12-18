package defpackage;

import j$.util.Objects;
public final class c40 {
    public static final c40 e = new c40(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public c40(int i, int i2, int i3) {
        int i4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if (ovc.P(i3)) {
            i4 = ovc.w(i3) * i2;
        } else {
            i4 = -1;
        }
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c40)) {
            return false;
        }
        c40 c40Var = (c40) obj;
        if (this.a == c40Var.a && this.b == c40Var.b && this.c == c40Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.a + ", channelCount=" + this.b + ", encoding=" + this.c + ']';
    }

    public c40(ew4 ew4Var) {
        this(ew4Var.P, ew4Var.N, ew4Var.Q);
    }
}
