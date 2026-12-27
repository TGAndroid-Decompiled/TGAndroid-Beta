package defpackage;

import java.io.EOFException;
public final class jv5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public jv5(t63 t63Var) {
        int V;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        ck9 ck9Var = (ck9) t63Var.b;
        long j = ck9Var.b;
        hk3 hk3Var = (hk3) t63Var.d;
        f81 f81Var = (f81) hk3Var.b;
        int i = ((lv5) t63Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = f81Var.read(bArr, i2, 3 - i2);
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
                int read2 = f81Var.read(bArr2, i3, 4 - i3);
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
            V = ((hk3Var.R() & 255) << 16) | ((hk3Var.R() & 255) << 8) | (hk3Var.R() & 255);
            this.c = V;
        } else if (i == 3) {
            V = hk3Var.U();
            this.c = V;
        } else {
            V = hk3Var.V();
            this.c = V;
        }
        if (i > 2) {
            hk3Var.R();
            byte R = hk3Var.R();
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
            if ((b4 & R) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & R) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & R) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = hk3Var.U();
                    V -= 4;
                    this.c = V;
                }
                if (z3) {
                    hk3Var.R();
                    V--;
                    this.c = V;
                }
                if ((R & b) != 0) {
                    hk3Var.R();
                    this.c = V - 1;
                }
            } else {
                if ((b & R) != 0) {
                    hk3Var.R();
                    V--;
                    this.c = V;
                }
                if (z3) {
                    hk3Var.R();
                    V--;
                    this.c = V;
                }
                if ((R & b2) != 0) {
                    this.g = hk3Var.V();
                    this.c = V - 4;
                }
            }
        }
        this.b = (int) (ck9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", jv5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
