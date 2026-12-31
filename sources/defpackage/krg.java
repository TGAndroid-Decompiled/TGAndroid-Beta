package defpackage;
public abstract class krg {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(ec3 ec3Var) {
        h48 h48Var = new h48(8);
        int i = n5g.a(ec3Var, h48Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ec3Var.f(h48Var.a, 0, 4, false);
        h48Var.N(0);
        int m = h48Var.m();
        if (m != 1463899717) {
            log.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static n5g b(int i, ec3 ec3Var, h48 h48Var) {
        n5g a2 = n5g.a(ec3Var, h48Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                qp8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    ec3Var.j((int) j2, false);
                    a2 = n5g.a(ec3Var, h48Var);
                } else {
                    throw k48.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
