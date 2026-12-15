package defpackage;
public final class pv8 {
    public final xt4 a;
    public final long b;

    public pv8(rv8 rv8Var, xt4 xt4Var) {
        long length;
        long j;
        this.a = xt4Var;
        long length2 = ((rv8Var.b.length() + rv8Var.a.length()) << 1) + 128;
        y86 y86Var = (y86) xt4Var.b;
        if (y86Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) y86Var.b).length << 2) + 64;
            if (((int[]) y86Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) y86Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
