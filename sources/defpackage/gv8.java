package defpackage;
public final class gv8 {
    public final dy3 a;
    public final long b;

    public gv8(iv8 iv8Var, dy3 dy3Var) {
        long length;
        long j;
        this.a = dy3Var;
        long length2 = ((iv8Var.b.length() + iv8Var.a.length()) << 1) + 128;
        e96 e96Var = (e96) dy3Var.b;
        if (e96Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) e96Var.b).length << 2) + 64;
            if (((int[]) e96Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) e96Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
