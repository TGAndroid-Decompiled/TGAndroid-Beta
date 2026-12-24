package defpackage;
public final class vha {
    public final long a;
    public final long b;

    public vha(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vha.class == obj.getClass()) {
            vha vhaVar = (vha) obj;
            if (this.a == vhaVar.a && this.b == vhaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
