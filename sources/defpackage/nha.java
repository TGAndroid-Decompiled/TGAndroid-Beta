package defpackage;
public final class nha {
    public final long a;
    public final long b;

    public nha(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nha.class == obj.getClass()) {
            nha nhaVar = (nha) obj;
            if (this.a == nhaVar.a && this.b == nhaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
