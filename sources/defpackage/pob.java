package defpackage;
public final class pob {
    public final int a;
    public final int b;

    public pob(int i, int i2) {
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
        if (obj == null || pob.class != obj.getClass()) {
            return false;
        }
        pob pobVar = (pob) obj;
        if (this.b == pobVar.b && this.a == pobVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
