package defpackage;

import java.io.EOFException;
public final class bl5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public bl5(wn3 wn3Var) {
        int M;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        b59 b59Var = (b59) wn3Var.b;
        long j = b59Var.b;
        tk3 tk3Var = (tk3) wn3Var.d;
        i61 i61Var = (i61) tk3Var.b;
        int i = ((dl5) wn3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = i61Var.read(bArr, i2, 3 - i2);
                if (read > 0) {
                    i2 += read;
                } else {
                    throw new EOFException();
                }
            }
            this.a = new String(bArr, "ISO-8859-1");
        } else {
            byte[] bArr2 = new byte[4];
            int i3 = 0;
            while (i3 < 4) {
                int read2 = i61Var.read(bArr2, i3, 4 - i3);
                if (read2 > 0) {
                    i3 += read2;
                } else {
                    throw new EOFException();
                }
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            M = ((tk3Var.H() & 255) << 16) | ((tk3Var.H() & 255) << 8) | (tk3Var.H() & 255);
            this.c = M;
        } else if (i == 3) {
            M = tk3Var.K();
            this.c = M;
        } else {
            M = tk3Var.M();
            this.c = M;
        }
        if (i > 2) {
            tk3Var.H();
            byte H = tk3Var.H();
            byte b5 = 64;
            if (i == 3) {
                b4 = 128;
                b2 = 0;
                b = 32;
                b3 = 0;
            } else {
                b = 64;
                b2 = 1;
                b5 = 4;
            }
            if ((b4 & H) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & H) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & H) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = tk3Var.K();
                    M -= 4;
                    this.c = M;
                }
                if (z3) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b) != 0) {
                    tk3Var.H();
                    this.c = M - 1;
                }
            } else {
                if ((b & H) != 0) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if (z3) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b2) != 0) {
                    this.g = tk3Var.M();
                    this.c = M - 4;
                }
            }
        }
        this.b = (int) (b59Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", bl5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
