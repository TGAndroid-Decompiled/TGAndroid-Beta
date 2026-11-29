package defpackage;
public final class gp8 {
    public final do4 a;
    public final long b;

    public gp8(ip8 ip8Var, do4 do4Var) {
        long length;
        long j;
        this.a = do4Var;
        long length2 = ((ip8Var.b.length() + ip8Var.a.length()) << 1) + 128;
        g46 g46Var = (g46) do4Var.b;
        if (g46Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) g46Var.b).length << 2) + 64;
            if (((int[]) g46Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) g46Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
