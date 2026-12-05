package defpackage;
public abstract class qqd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(bd3 bd3Var) {
        l48 l48Var = new l48(8);
        int i = m4d.a(bd3Var, l48Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        bd3Var.d(l48Var.a, 0, 4, false);
        l48Var.N(0);
        int m = l48Var.m();
        if (m != 1463899717) {
            qnd.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static m4d b(int i, bd3 bd3Var, l48 l48Var) {
        m4d a2 = m4d.a(bd3Var, l48Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                a10.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    bd3Var.l((int) j2, false);
                    a2 = m4d.a(bd3Var, l48Var);
                } else {
                    throw o48.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
