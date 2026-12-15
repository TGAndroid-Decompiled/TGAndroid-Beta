package defpackage;
public final class ctb {
    public final int a;
    public final int b;

    public ctb(int i, int i2) {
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
        if (obj == null || ctb.class != obj.getClass()) {
            return false;
        }
        ctb ctbVar = (ctb) obj;
        if (this.b == ctbVar.b && this.a == ctbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
