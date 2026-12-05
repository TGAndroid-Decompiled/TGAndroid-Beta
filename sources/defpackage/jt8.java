package defpackage;
public final class jt8 {
    public final cq4 a;
    public final long b;

    public jt8(lt8 lt8Var, cq4 cq4Var) {
        long length;
        long j;
        this.a = cq4Var;
        long length2 = ((lt8Var.b.length() + lt8Var.a.length()) << 1) + 128;
        q66 q66Var = (q66) cq4Var.b;
        if (q66Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) q66Var.b).length << 2) + 64;
            if (((int[]) q66Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) q66Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
