package defpackage;

import java.io.EOFException;
public final class gk5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public gk5(zm3 zm3Var) {
        int L;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        u49 u49Var = (u49) zm3Var.b;
        long j = u49Var.b;
        ui4 ui4Var = (ui4) zm3Var.d;
        j51 j51Var = (j51) ui4Var.b;
        int i = ((ik5) zm3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = j51Var.read(bArr, i2, 3 - i2);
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
                int read2 = j51Var.read(bArr2, i3, 4 - i3);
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
            L = ((ui4Var.J() & 255) << 16) | ((ui4Var.J() & 255) << 8) | (ui4Var.J() & 255);
            this.c = L;
        } else if (i == 3) {
            L = ui4Var.K();
            this.c = L;
        } else {
            L = ui4Var.L();
            this.c = L;
        }
        if (i > 2) {
            ui4Var.J();
            byte J = ui4Var.J();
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
            if ((b4 & J) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & J) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & J) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = ui4Var.K();
                    L -= 4;
                    this.c = L;
                }
                if (z3) {
                    ui4Var.J();
                    L--;
                    this.c = L;
                }
                if ((J & b) != 0) {
                    ui4Var.J();
                    this.c = L - 1;
                }
            } else {
                if ((b & J) != 0) {
                    ui4Var.J();
                    L--;
                    this.c = L;
                }
                if (z3) {
                    ui4Var.J();
                    L--;
                    this.c = L;
                }
                if ((J & b2) != 0) {
                    this.g = ui4Var.L();
                    this.c = L - 4;
                }
            }
        }
        this.b = (int) (u49Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", gk5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
