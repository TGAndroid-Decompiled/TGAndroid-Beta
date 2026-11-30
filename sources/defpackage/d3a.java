package defpackage;
public final class d3a {
    public final long a;
    public final long b;

    public d3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d3a.class == obj.getClass()) {
            d3a d3aVar = (d3a) obj;
            if (this.a == d3aVar.a && this.b == d3aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
