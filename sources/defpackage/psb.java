package defpackage;
public final class psb {
    public final int a;
    public final int b;

    public psb(int i, int i2) {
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
        if (obj == null || psb.class != obj.getClass()) {
            return false;
        }
        psb psbVar = (psb) obj;
        if (this.b == psbVar.b && this.a == psbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
