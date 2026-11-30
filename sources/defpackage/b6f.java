package defpackage;
public abstract class b6f {
    public static long a(i18 i18Var, int i, int i2) {
        i18Var.N(i);
        if (i18Var.a() >= 5) {
            int m = i18Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && i18Var.A() >= 7 && i18Var.a() >= 7 && (i18Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                i18Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
