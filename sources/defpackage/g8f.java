package defpackage;
public abstract class g8f {
    public static long a(d38 d38Var, int i, int i2) {
        d38Var.N(i);
        if (d38Var.a() >= 5) {
            int m = d38Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && d38Var.A() >= 7 && d38Var.a() >= 7 && (d38Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                d38Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
