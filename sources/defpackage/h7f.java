package defpackage;
public abstract class h7f {
    public static long a(n28 n28Var, int i, int i2) {
        n28Var.N(i);
        if (n28Var.a() >= 5) {
            int m = n28Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && n28Var.A() >= 7 && n28Var.a() >= 7 && (n28Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                n28Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
