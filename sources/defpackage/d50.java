package defpackage;

import j$.util.Objects;
public final class d50 {
    public static final d50 e = new d50(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public d50(int i, int i2, int i3) {
        int i4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if (ayc.P(i3)) {
            i4 = ayc.w(i3) * i2;
        } else {
            i4 = -1;
        }
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d50)) {
            return false;
        }
        d50 d50Var = (d50) obj;
        if (this.a == d50Var.a && this.b == d50Var.b && this.c == d50Var.c) {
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

    public d50(ix4 ix4Var) {
        this(ix4Var.P, ix4Var.N, ix4Var.Q);
    }
}
