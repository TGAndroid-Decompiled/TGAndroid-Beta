package defpackage;

import java.io.EOFException;
public final class to5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public to5(wo3 wo3Var) {
        int Z;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        ka9 ka9Var = (ka9) wo3Var.b;
        long j = ka9Var.b;
        fj4 fj4Var = (fj4) wo3Var.d;
        r61 r61Var = (r61) fj4Var.b;
        int i = ((vo5) wo3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = r61Var.read(bArr, i2, 3 - i2);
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
                int read2 = r61Var.read(bArr2, i3, 4 - i3);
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
            Z = ((fj4Var.X() & 255) << 16) | ((fj4Var.X() & 255) << 8) | (fj4Var.X() & 255);
            this.c = Z;
        } else if (i == 3) {
            Z = fj4Var.Y();
            this.c = Z;
        } else {
            Z = fj4Var.Z();
            this.c = Z;
        }
        if (i > 2) {
            fj4Var.X();
            byte X = fj4Var.X();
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
            if ((b4 & X) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & X) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & X) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = fj4Var.Y();
                    Z -= 4;
                    this.c = Z;
                }
                if (z3) {
                    fj4Var.X();
                    Z--;
                    this.c = Z;
                }
                if ((X & b) != 0) {
                    fj4Var.X();
                    this.c = Z - 1;
                }
            } else {
                if ((b & X) != 0) {
                    fj4Var.X();
                    Z--;
                    this.c = Z;
                }
                if (z3) {
                    fj4Var.X();
                    Z--;
                    this.c = Z;
                }
                if ((X & b2) != 0) {
                    this.g = fj4Var.Z();
                    this.c = Z - 4;
                }
            }
        }
        this.b = (int) (ka9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", to5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
