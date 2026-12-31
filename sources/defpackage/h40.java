package defpackage;

import j$.util.Objects;
public final class h40 {
    public static final h40 e = new h40(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public h40(int i, int i2, int i3) {
        int i4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if (pjf.P(i3)) {
            i4 = pjf.w(i3) * i2;
        } else {
            i4 = -1;
        }
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h40)) {
            return false;
        }
        h40 h40Var = (h40) obj;
        if (this.a == h40Var.a && this.b == h40Var.b && this.c == h40Var.c) {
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

    public h40(qq4 qq4Var) {
        this(qq4Var.P, qq4Var.N, qq4Var.Q);
    }
}
