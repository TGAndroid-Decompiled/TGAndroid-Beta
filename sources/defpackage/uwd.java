package defpackage;
public abstract class uwd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(sd3 sd3Var) {
        m88 m88Var = new m88(8);
        int i = sad.a(sd3Var, m88Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        sd3Var.d(m88Var.a, 0, 4, false);
        m88Var.N(0);
        int m = m88Var.m();
        if (m != 1463899717) {
            rtd.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static sad b(int i, sd3 sd3Var, m88 m88Var) {
        sad a2 = sad.a(sd3Var, m88Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                vu8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    sd3Var.m((int) j2, false);
                    a2 = sad.a(sd3Var, m88Var);
                } else {
                    throw p88.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
