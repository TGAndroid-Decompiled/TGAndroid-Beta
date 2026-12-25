package defpackage;
public final class vga {
    public final long a;
    public final long b;

    public vga(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vga.class == obj.getClass()) {
            vga vgaVar = (vga) obj;
            if (this.a == vgaVar.a && this.b == vgaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
