package defpackage;
public abstract class itd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(yd3 yd3Var) {
        s68 s68Var = new s68(8);
        int i = h7d.a(yd3Var, s68Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        yd3Var.f(s68Var.a, 0, 4, false);
        s68Var.N(0);
        int m = s68Var.m();
        if (m != 1463899717) {
            jqd.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static h7d b(int i, yd3 yd3Var, s68 s68Var) {
        h7d a2 = h7d.a(yd3Var, s68Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                ct8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    yd3Var.l((int) j2, false);
                    a2 = h7d.a(yd3Var, s68Var);
                } else {
                    throw v68.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
