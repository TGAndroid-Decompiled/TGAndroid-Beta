package defpackage;
public abstract class f8f {
    public static long a(c38 c38Var, int i, int i2) {
        c38Var.N(i);
        if (c38Var.a() >= 5) {
            int m = c38Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && c38Var.A() >= 7 && c38Var.a() >= 7 && (c38Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                c38Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
