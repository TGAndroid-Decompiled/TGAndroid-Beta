package defpackage;
public final class tlb {
    public final int a;
    public final int b;

    public tlb(int i, int i2) {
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
        if (obj == null || tlb.class != obj.getClass()) {
            return false;
        }
        tlb tlbVar = (tlb) obj;
        if (this.b == tlbVar.b && this.a == tlbVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
