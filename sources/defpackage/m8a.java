package defpackage;
public final class m8a {
    public final long a;
    public final long b;

    public m8a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m8a.class == obj.getClass()) {
            m8a m8aVar = (m8a) obj;
            if (this.a == m8aVar.a && this.b == m8aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
