package defpackage;

import j$.util.Objects;
public final class m40 {
    public static final m40 e = new m40(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public m40(int i, int i2, int i3) {
        int i4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if (lbf.P(i3)) {
            i4 = lbf.w(i3) * i2;
        } else {
            i4 = -1;
        }
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) obj;
        if (this.a == m40Var.a && this.b == m40Var.b && this.c == m40Var.c) {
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

    public m40(et4 et4Var) {
        this(et4Var.P, et4Var.N, et4Var.Q);
    }
}
