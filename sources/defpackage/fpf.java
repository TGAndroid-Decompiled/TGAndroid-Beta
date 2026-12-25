package defpackage;
public abstract class fpf {
    public static long a(yd8 yd8Var, int i, int i2) {
        yd8Var.N(i);
        if (yd8Var.a() >= 5) {
            int m = yd8Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && yd8Var.A() >= 7 && yd8Var.a() >= 7 && (yd8Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                yd8Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
