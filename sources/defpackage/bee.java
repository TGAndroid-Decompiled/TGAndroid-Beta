package defpackage;
public final class bee {
    public final int a;
    public final int b;

    public bee(int i, int i2) {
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
        if (obj == null || bee.class != obj.getClass()) {
            return false;
        }
        bee beeVar = (bee) obj;
        if (this.b == beeVar.b && this.a == beeVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
