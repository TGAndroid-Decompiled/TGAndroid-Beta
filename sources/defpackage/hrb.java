package defpackage;
public final class hrb {
    public final int a;
    public final int b;

    public hrb(int i, int i2) {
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
        if (obj == null || hrb.class != obj.getClass()) {
            return false;
        }
        hrb hrbVar = (hrb) obj;
        if (this.b == hrbVar.b && this.a == hrbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
