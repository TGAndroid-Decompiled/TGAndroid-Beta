package defpackage;
public final class l29 {
    public final lu4 a;
    public final long b;

    public l29(n29 n29Var, lu4 lu4Var) {
        long length;
        long j;
        this.a = lu4Var;
        long length2 = ((n29Var.b.length() + n29Var.a.length()) << 1) + 128;
        fe6 fe6Var = (fe6) lu4Var.b;
        if (fe6Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) fe6Var.b).length << 2) + 64;
            if (((int[]) fe6Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) fe6Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
