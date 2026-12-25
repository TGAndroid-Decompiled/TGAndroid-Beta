package defpackage;
public abstract class b5e {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(vg3 vg3Var) {
        yd8 yd8Var = new yd8(8);
        int i = yid.a(vg3Var, yd8Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        vg3Var.h(yd8Var.a, 0, 4, false);
        yd8Var.N(0);
        int m = yd8Var.m();
        if (m != 1463899717) {
            b2e.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static yid b(int i, vg3 vg3Var, yd8 yd8Var) {
        yid a2 = yid.a(vg3Var, yd8Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                k09.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    vg3Var.i((int) j2, false);
                    a2 = yid.a(vg3Var, yd8Var);
                } else {
                    throw be8.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
