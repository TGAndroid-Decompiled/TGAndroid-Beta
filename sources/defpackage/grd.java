package defpackage;
public abstract class grd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(kd3 kd3Var) {
        o58 o58Var = new o58(8);
        int i = e5d.a(kd3Var, o58Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        kd3Var.d(o58Var.a, 0, 4, false);
        o58Var.N(0);
        int m = o58Var.m();
        if (m != 1463899717) {
            hod.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static e5d b(int i, kd3 kd3Var, o58 o58Var) {
        e5d a2 = e5d.a(kd3Var, o58Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                j10.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    kd3Var.l((int) j2, false);
                    a2 = e5d.a(kd3Var, o58Var);
                } else {
                    throw r58.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
