package defpackage;
public final class e3c {
    public final int a;
    public final int b;

    public e3c(int i, int i2) {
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
        if (obj == null || e3c.class != obj.getClass()) {
            return false;
        }
        e3c e3cVar = (e3c) obj;
        if (this.b == e3cVar.b && this.a == e3cVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
