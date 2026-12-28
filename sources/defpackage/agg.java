package defpackage;
public abstract class agg {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(sd3 sd3Var) {
        z68 z68Var = new z68(8);
        int i = ytf.a(sd3Var, z68Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        sd3Var.i(z68Var.a, 0, 4, false);
        z68Var.N(0);
        int m = z68Var.m();
        if (m != 1463899717) {
            cdg.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static ytf b(int i, sd3 sd3Var, z68 z68Var) {
        ytf a2 = ytf.a(sd3Var, z68Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                vs8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    sd3Var.h((int) j2, false);
                    a2 = ytf.a(sd3Var, z68Var);
                } else {
                    throw c78.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
