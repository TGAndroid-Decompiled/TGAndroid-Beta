package defpackage;
public final class mv8 {
    public final vt4 a;
    public final long b;

    public mv8(ov8 ov8Var, vt4 vt4Var) {
        long length;
        long j;
        this.a = vt4Var;
        long length2 = ((ov8Var.b.length() + ov8Var.a.length()) << 1) + 128;
        w86 w86Var = (w86) vt4Var.b;
        if (w86Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) w86Var.b).length << 2) + 64;
            if (((int[]) w86Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) w86Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
