package defpackage;
public abstract class j6e {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(xg3 xg3Var) {
        ye8 ye8Var = new ye8(8);
        int i = hkd.a(xg3Var, ye8Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        xg3Var.h(ye8Var.a, 0, 4, false);
        ye8Var.N(0);
        int m = ye8Var.m();
        if (m != 1463899717) {
            j3e.d("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static hkd b(int i, xg3 xg3Var, ye8 ye8Var) {
        hkd a2 = hkd.a(xg3Var, ye8Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                j19.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    xg3Var.i((int) j2, false);
                    a2 = hkd.a(xg3Var, ye8Var);
                } else {
                    throw bf8.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
