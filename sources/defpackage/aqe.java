package defpackage;
public final class aqe {
    public final int a;
    public final int b;

    public aqe(int i, int i2) {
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
        if (obj == null || aqe.class != obj.getClass()) {
            return false;
        }
        aqe aqeVar = (aqe) obj;
        if (this.b == aqeVar.b && this.a == aqeVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
