package defpackage;
public final class ivb {
    public final int a;
    public final int b;

    public ivb(int i, int i2) {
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
        if (obj == null || ivb.class != obj.getClass()) {
            return false;
        }
        ivb ivbVar = (ivb) obj;
        if (this.b == ivbVar.b && this.a == ivbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
