package defpackage;
public final class mu8 {
    public final it4 a;
    public final long b;

    public mu8(ou8 ou8Var, it4 it4Var) {
        long length;
        long j;
        this.a = it4Var;
        long length2 = ((ou8Var.b.length() + ou8Var.a.length()) << 1) + 128;
        a86 a86Var = (a86) it4Var.b;
        if (a86Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) a86Var.b).length << 2) + 64;
            if (((int[]) a86Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) a86Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
