package defpackage;
public final class fga {
    public final long a;
    public final long b;

    public fga(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fga.class == obj.getClass()) {
            fga fgaVar = (fga) obj;
            if (this.a == fgaVar.a && this.b == fgaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
