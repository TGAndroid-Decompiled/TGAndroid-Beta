package defpackage;
public final class fq8 {
    public final wn4 a;
    public final long b;

    public fq8(hq8 hq8Var, wn4 wn4Var) {
        long length;
        long j;
        this.a = wn4Var;
        long length2 = ((hq8Var.b.length() + hq8Var.a.length()) << 1) + 128;
        o46 o46Var = (o46) wn4Var.b;
        if (o46Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) o46Var.b).length << 2) + 64;
            if (((int[]) o46Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) o46Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
