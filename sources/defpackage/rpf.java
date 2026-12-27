package defpackage;
public abstract class rpf {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(pg3 pg3Var) {
        te8 te8Var = new te8(8);
        int i = o3f.a(pg3Var, te8Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        pg3Var.e(te8Var.a, 0, 4, false);
        te8Var.N(0);
        int m = te8Var.m();
        if (m != 1463899717) {
            rmf.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static o3f b(int i, pg3 pg3Var, te8 te8Var) {
        o3f a2 = o3f.a(pg3Var, te8Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                g19.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    pg3Var.j((int) j2, false);
                    a2 = o3f.a(pg3Var, te8Var);
                } else {
                    throw we8.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
