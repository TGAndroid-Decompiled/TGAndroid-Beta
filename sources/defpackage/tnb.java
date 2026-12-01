package defpackage;
public final class tnb {
    public final int a;
    public final int b;

    public tnb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tnb.class != obj.getClass()) {
            return false;
        }
        tnb tnbVar = (tnb) obj;
        if (this.b == tnbVar.b && this.a == tnbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
