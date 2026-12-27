package defpackage;

import j$.util.Objects;
public final class b50 {
    public static final b50 e = new b50(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public b50(int i, int i2, int i3) {
        int i4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if (ghe.P(i3)) {
            i4 = ghe.w(i3) * i2;
        } else {
            i4 = -1;
        }
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b50)) {
            return false;
        }
        b50 b50Var = (b50) obj;
        if (this.a == b50Var.a && this.b == b50Var.b && this.c == b50Var.c) {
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

    public b50(cx4 cx4Var) {
        this(cx4Var.P, cx4Var.N, cx4Var.Q);
    }
}
