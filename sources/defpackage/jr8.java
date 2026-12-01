package defpackage;
public final class jr8 {
    public final ap4 a;
    public final long b;

    public jr8(lr8 lr8Var, ap4 ap4Var) {
        long length;
        long j;
        this.a = ap4Var;
        long length2 = ((lr8Var.b.length() + lr8Var.a.length()) << 1) + 128;
        m56 m56Var = (m56) ap4Var.b;
        if (m56Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) m56Var.b).length << 2) + 64;
            if (((int[]) m56Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) m56Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
