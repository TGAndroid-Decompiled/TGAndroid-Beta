package defpackage;
public final class k8a {
    public final long a;
    public final long b;

    public k8a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k8a.class == obj.getClass()) {
            k8a k8aVar = (k8a) obj;
            if (this.a == k8aVar.a && this.b == k8aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
