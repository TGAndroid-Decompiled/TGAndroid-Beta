package defpackage;
public abstract class nrd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(md3 md3Var) {
        z58 z58Var = new z58(8);
        int i = o5d.a(md3Var, z58Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        md3Var.d(z58Var.a, 0, 4, false);
        z58Var.N(0);
        int m = z58Var.m();
        if (m != 1463899717) {
            ood.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static o5d b(int i, md3 md3Var, z58 z58Var) {
        o5d a2 = o5d.a(md3Var, z58Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                k10.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    md3Var.l((int) j2, false);
                    a2 = o5d.a(md3Var, z58Var);
                } else {
                    throw c68.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
