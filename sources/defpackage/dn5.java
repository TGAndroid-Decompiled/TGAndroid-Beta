package defpackage;

import java.io.EOFException;
public final class dn5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public dn5(oo3 oo3Var) {
        int d0;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        w79 w79Var = (w79) oo3Var.b;
        long j = w79Var.b;
        gj4 gj4Var = (gj4) oo3Var.d;
        h61 h61Var = (h61) gj4Var.b;
        int i = ((fn5) oo3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = h61Var.read(bArr, i2, 3 - i2);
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
                int read2 = h61Var.read(bArr2, i3, 4 - i3);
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
            d0 = ((gj4Var.a0() & 255) << 16) | ((gj4Var.a0() & 255) << 8) | (gj4Var.a0() & 255);
            this.c = d0;
        } else if (i == 3) {
            d0 = gj4Var.c0();
            this.c = d0;
        } else {
            d0 = gj4Var.d0();
            this.c = d0;
        }
        if (i > 2) {
            gj4Var.a0();
            byte a0 = gj4Var.a0();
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
            if ((b4 & a0) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & a0) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & a0) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = gj4Var.c0();
                    d0 -= 4;
                    this.c = d0;
                }
                if (z3) {
                    gj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if ((a0 & b) != 0) {
                    gj4Var.a0();
                    this.c = d0 - 1;
                }
            } else {
                if ((b & a0) != 0) {
                    gj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if (z3) {
                    gj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if ((a0 & b2) != 0) {
                    this.g = gj4Var.d0();
                    this.c = d0 - 4;
                }
            }
        }
        this.b = (int) (w79Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", dn5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
