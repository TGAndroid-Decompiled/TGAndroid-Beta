package defpackage;
public abstract class m4i {
    public static long a(r88 r88Var, int i, int i2) {
        r88Var.N(i);
        if (r88Var.a() >= 5) {
            int m = r88Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && r88Var.A() >= 7 && r88Var.a() >= 7 && (r88Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                r88Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
