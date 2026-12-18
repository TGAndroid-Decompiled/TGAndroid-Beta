package defpackage;
public abstract class u3e {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(tf3 tf3Var) {
        jd8 jd8Var = new jd8(8);
        int i = thd.a(tf3Var, jd8Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        tf3Var.l(jd8Var.a, 0, 4, false);
        jd8Var.N(0);
        int m = jd8Var.m();
        if (m != 1463899717) {
            v0e.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static thd b(int i, tf3 tf3Var, jd8 jd8Var) {
        thd a2 = thd.a(tf3Var, jd8Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                wz8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    tf3Var.h((int) j2, false);
                    a2 = thd.a(tf3Var, jd8Var);
                } else {
                    throw md8.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
