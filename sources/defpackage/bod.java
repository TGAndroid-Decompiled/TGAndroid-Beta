package defpackage;
public abstract class bod {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(ic3 ic3Var) {
        n28 n28Var = new n28(8);
        int i = y1d.a(ic3Var, n28Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ic3Var.d(n28Var.a, 0, 4, false);
        n28Var.N(0);
        int m = n28Var.m();
        if (m != 1463899717) {
            bld.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static y1d b(int i, ic3 ic3Var, n28 n28Var) {
        y1d a2 = y1d.a(ic3Var, n28Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                m00.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    ic3Var.l((int) j2, false);
                    a2 = y1d.a(ic3Var, n28Var);
                } else {
                    throw q28.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
