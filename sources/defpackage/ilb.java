package defpackage;
public final class ilb {
    public final int a;
    public final int b;

    public ilb(int i, int i2) {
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
        if (obj == null || ilb.class != obj.getClass()) {
            return false;
        }
        ilb ilbVar = (ilb) obj;
        if (this.b == ilbVar.b && this.a == ilbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
