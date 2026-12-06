package defpackage;
public final class o6a {
    public final long a;
    public final long b;

    public o6a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o6a.class == obj.getClass()) {
            o6a o6aVar = (o6a) obj;
            if (this.a == o6aVar.a && this.b == o6aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
