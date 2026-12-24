package defpackage;
public final class ix8 {
    public final xq4 a;
    public final long b;

    public ix8(kx8 kx8Var, xq4 xq4Var) {
        long length;
        long j;
        this.a = xq4Var;
        long length2 = ((kx8Var.b.length() + kx8Var.a.length()) << 1) + 128;
        n96 n96Var = (n96) xq4Var.b;
        if (n96Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) n96Var.b).length << 2) + 64;
            if (((int[]) n96Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) n96Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
