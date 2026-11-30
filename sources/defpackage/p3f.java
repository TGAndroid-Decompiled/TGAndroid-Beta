package defpackage;
public abstract class p3f {
    public static long a(b08 b08Var, int i, int i2) {
        b08Var.N(i);
        if (b08Var.a() >= 5) {
            int m = b08Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && b08Var.A() >= 7 && b08Var.a() >= 7 && (b08Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                b08Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
