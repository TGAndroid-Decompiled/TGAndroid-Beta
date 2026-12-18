package defpackage;
public final class d1c {
    public final int a;
    public final int b;

    public d1c(int i, int i2) {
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
        if (obj == null || d1c.class != obj.getClass()) {
            return false;
        }
        d1c d1cVar = (d1c) obj;
        if (this.b == d1cVar.b && this.a == d1cVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
