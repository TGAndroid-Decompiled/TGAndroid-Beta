package defpackage;
public final class gr8 {
    public final zo4 a;
    public final long b;

    public gr8(ir8 ir8Var, zo4 zo4Var) {
        long length;
        long j;
        this.a = zo4Var;
        long length2 = ((ir8Var.b.length() + ir8Var.a.length()) << 1) + 128;
        l56 l56Var = (l56) zo4Var.b;
        if (l56Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) l56Var.b).length << 2) + 64;
            if (((int[]) l56Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) l56Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
