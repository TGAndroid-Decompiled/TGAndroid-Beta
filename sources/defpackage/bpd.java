package defpackage;
public abstract class bpd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(bd3 bd3Var) {
        d38 d38Var = new d38(8);
        int i = x2d.a(bd3Var, d38Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        bd3Var.d(d38Var.a, 0, 4, false);
        d38Var.N(0);
        int m = d38Var.m();
        if (m != 1463899717) {
            bmd.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static x2d b(int i, bd3 bd3Var, d38 d38Var) {
        x2d a2 = x2d.a(bd3Var, d38Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                z00.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    bd3Var.l((int) j2, false);
                    a2 = x2d.a(bd3Var, d38Var);
                } else {
                    throw g38.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
