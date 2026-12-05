package defpackage;
public final class dqb {
    public final int a;
    public final int b;

    public dqb(int i, int i2) {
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
        if (obj == null || dqb.class != obj.getClass()) {
            return false;
        }
        dqb dqbVar = (dqb) obj;
        if (this.b == dqbVar.b && this.a == dqbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
