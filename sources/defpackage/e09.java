package defpackage;
public final class e09 {
    public final byte a;
    public final wvb b;
    public final n08 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public e09(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new wvb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new n08();
                return;
            default:
                this.b = new wvb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new n08();
                return;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(n08 n08Var) {
        int i = n08Var.b;
        if (n08Var.a() >= 9) {
            byte[] bArr = new byte[9];
            n08Var.k(0, 9, bArr);
            n08Var.N(i);
            byte b = bArr[0];
            if ((b & 196) == 68) {
                byte b2 = bArr[2];
                if ((b2 & 4) == 4) {
                    byte b3 = bArr[4];
                    if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                        long j = b;
                        long j2 = b2;
                        return (((56 & j) >> 3) << 30) | ((j & 3) << 28) | ((bArr[1] & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
                    }
                    return -9223372036854775807L;
                }
                return -9223372036854775807L;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    public final void a(kc3 kc3Var) {
        byte b = this.a;
        n08 n08Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = ifc.b;
                n08Var.L(bArr.length, bArr);
                this.d = true;
                kc3Var.f = 0;
                return;
            default:
                byte[] bArr2 = ifc.b;
                n08Var.L(bArr2.length, bArr2);
                this.d = true;
                kc3Var.f = 0;
                return;
        }
    }
}
