package defpackage;
public abstract class pld {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(kc3 kc3Var) {
        n08 n08Var = new n08(8);
        int i = nzc.a(kc3Var, n08Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        kc3Var.d(n08Var.a, 0, 4, false);
        n08Var.N(0);
        int m = n08Var.m();
        if (m != 1463899717) {
            rid.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static nzc b(int i, kc3 kc3Var, n08 n08Var) {
        nzc a2 = nzc.a(kc3Var, n08Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                b10.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    kc3Var.m((int) j2, false);
                    a2 = nzc.a(kc3Var, n08Var);
                } else {
                    throw q08.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
