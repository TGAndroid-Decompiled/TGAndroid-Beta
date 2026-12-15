package defpackage;
public final class qv8 {
    public final yt4 a;
    public final long b;

    public qv8(sv8 sv8Var, yt4 yt4Var) {
        long length;
        long j;
        this.a = yt4Var;
        long length2 = ((sv8Var.b.length() + sv8Var.a.length()) << 1) + 128;
        z86 z86Var = (z86) yt4Var.b;
        if (z86Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) z86Var.b).length << 2) + 64;
            if (((int[]) z86Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) z86Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
