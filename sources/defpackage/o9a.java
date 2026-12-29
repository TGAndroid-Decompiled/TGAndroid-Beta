package defpackage;
public final class o9a {
    public final long a;
    public final long b;

    public o9a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o9a.class == obj.getClass()) {
            o9a o9aVar = (o9a) obj;
            if (this.a == o9aVar.a && this.b == o9aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
