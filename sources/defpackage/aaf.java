package defpackage;
public abstract class aaf {
    public static long a(l48 l48Var, int i, int i2) {
        l48Var.N(i);
        if (l48Var.a() >= 5) {
            int m = l48Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && l48Var.A() >= 7 && l48Var.a() >= 7 && (l48Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                l48Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
