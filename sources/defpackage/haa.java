package defpackage;
public final class haa {
    public final long a;
    public final long b;

    public haa(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && haa.class == obj.getClass()) {
            haa haaVar = (haa) obj;
            if (this.a == haaVar.a && this.b == haaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
