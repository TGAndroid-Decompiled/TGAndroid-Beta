package defpackage;
public final class ax8 {
    public final ey3 a;
    public final long b;

    public ax8(cx8 cx8Var, ey3 ey3Var) {
        long length;
        long j;
        this.a = ey3Var;
        long length2 = ((cx8Var.b.length() + cx8Var.a.length()) << 1) + 128;
        i96 i96Var = (i96) ey3Var.b;
        if (i96Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) i96Var.b).length << 2) + 64;
            if (((int[]) i96Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) i96Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
