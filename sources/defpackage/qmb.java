package defpackage;
public final class qmb {
    public final int a;
    public final int b;

    public qmb(int i, int i2) {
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
        if (obj == null || qmb.class != obj.getClass()) {
            return false;
        }
        qmb qmbVar = (qmb) obj;
        if (this.b == qmbVar.b && this.a == qmbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
