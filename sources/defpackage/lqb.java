package defpackage;
public final class lqb {
    public final int a;
    public final int b;

    public lqb(int i, int i2) {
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
        if (obj == null || lqb.class != obj.getClass()) {
            return false;
        }
        lqb lqbVar = (lqb) obj;
        if (this.b == lqbVar.b && this.a == lqbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
