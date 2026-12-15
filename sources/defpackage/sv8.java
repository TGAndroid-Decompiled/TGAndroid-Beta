package defpackage;
public final class sv8 {
    public final yt4 a;
    public final long b;

    public sv8(uv8 uv8Var, yt4 yt4Var) {
        long length;
        long j;
        this.a = yt4Var;
        long length2 = ((uv8Var.b.length() + uv8Var.a.length()) << 1) + 128;
        b96 b96Var = (b96) yt4Var.b;
        if (b96Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) b96Var.b).length << 2) + 64;
            if (((int[]) b96Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) b96Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
