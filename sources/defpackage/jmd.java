package defpackage;
public final class jmd {
    public final int a;
    public final int b;

    public jmd(int i, int i2) {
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
        if (obj == null || jmd.class != obj.getClass()) {
            return false;
        }
        jmd jmdVar = (jmd) obj;
        if (this.b == jmdVar.b && this.a == jmdVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
