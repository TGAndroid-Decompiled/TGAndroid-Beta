package defpackage;
public final class bs8 {
    public final oj3 a;
    public final long b;

    public bs8(ds8 ds8Var, oj3 oj3Var) {
        long length;
        long j;
        this.a = oj3Var;
        long length2 = ((ds8Var.b.length() + ds8Var.a.length()) << 1) + 128;
        x56 x56Var = (x56) oj3Var.b;
        if (x56Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) x56Var.b).length << 2) + 64;
            if (((int[]) x56Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) x56Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
