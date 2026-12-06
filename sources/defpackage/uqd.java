package defpackage;
public abstract class uqd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(hd3 hd3Var) {
        r48 r48Var = new r48(8);
        int i = t4d.a(hd3Var, r48Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        hd3Var.d(r48Var.a, 0, 4, false);
        r48Var.N(0);
        int m = r48Var.m();
        if (m != 1463899717) {
            vnd.c("WavHeaderReader", "Unsupported form type: " + m);
            return false;
        }
        return true;
    }

    public static t4d b(int i, hd3 hd3Var, r48 r48Var) {
        t4d a2 = t4d.a(hd3Var, r48Var);
        while (true) {
            int i2 = a2.a;
            if (i2 != i) {
                f10.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                long j = a2.b;
                long j2 = 8 + j;
                if (j % 2 != 0) {
                    j2 = 9 + j;
                }
                if (j2 <= 2147483647L) {
                    hd3Var.l((int) j2, false);
                    a2 = t4d.a(hd3Var, r48Var);
                } else {
                    throw u48.d("Chunk is too large (~2GB+) to skip; id: " + i2);
                }
            } else {
                return a2;
            }
        }
    }
}
