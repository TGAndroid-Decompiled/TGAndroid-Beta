package defpackage;
public final class drb {
    public final int a;
    public final int b;

    public drb(int i, int i2) {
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
        if (obj == null || drb.class != obj.getClass()) {
            return false;
        }
        drb drbVar = (drb) obj;
        if (this.b == drbVar.b && this.a == drbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
