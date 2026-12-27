package defpackage;
public final class t39 {
    public final us4 a;
    public final long b;

    public t39(v39 v39Var, us4 us4Var) {
        long length;
        long j;
        this.a = us4Var;
        long length2 = ((v39Var.b.length() + v39Var.a.length()) << 1) + 128;
        gf6 gf6Var = (gf6) us4Var.b;
        if (gf6Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) gf6Var.b).length << 2) + 64;
            if (((int[]) gf6Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) gf6Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
