package defpackage;

import java.io.EOFException;
public final class hm5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public hm5(un3 un3Var) {
        int R;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        z69 z69Var = (z69) un3Var.b;
        long j = z69Var.b;
        li4 li4Var = (li4) un3Var.d;
        u51 u51Var = (u51) li4Var.b;
        int i = ((jm5) un3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = u51Var.read(bArr, i2, 3 - i2);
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
                int read2 = u51Var.read(bArr2, i3, 4 - i3);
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
            R = ((li4Var.P() & 255) << 16) | ((li4Var.P() & 255) << 8) | (li4Var.P() & 255);
            this.c = R;
        } else if (i == 3) {
            R = li4Var.Q();
            this.c = R;
        } else {
            R = li4Var.R();
            this.c = R;
        }
        if (i > 2) {
            li4Var.P();
            byte P = li4Var.P();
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
            if ((b4 & P) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & P) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & P) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = li4Var.Q();
                    R -= 4;
                    this.c = R;
                }
                if (z3) {
                    li4Var.P();
                    R--;
                    this.c = R;
                }
                if ((P & b) != 0) {
                    li4Var.P();
                    this.c = R - 1;
                }
            } else {
                if ((b & P) != 0) {
                    li4Var.P();
                    R--;
                    this.c = R;
                }
                if (z3) {
                    li4Var.P();
                    R--;
                    this.c = R;
                }
                if ((P & b2) != 0) {
                    this.g = li4Var.R();
                    this.c = R - 4;
                }
            }
        }
        this.b = (int) (z69Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", hm5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
