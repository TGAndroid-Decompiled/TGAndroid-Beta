package defpackage;
public final class pt8 {
    public final et4 a;
    public final long b;

    public pt8(rt8 rt8Var, et4 et4Var) {
        long length;
        long j;
        this.a = et4Var;
        long length2 = ((rt8Var.b.length() + rt8Var.a.length()) << 1) + 128;
        v66 v66Var = (v66) et4Var.b;
        if (v66Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) v66Var.b).length << 2) + 64;
            if (((int[]) v66Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) v66Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
