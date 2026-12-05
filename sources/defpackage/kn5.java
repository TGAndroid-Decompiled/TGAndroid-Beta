package defpackage;

import java.io.EOFException;
public final class kn5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public kn5(oo3 oo3Var) {
        int T;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        f99 f99Var = (f99) oo3Var.b;
        long j = f99Var.b;
        qj4 qj4Var = (qj4) oo3Var.d;
        h61 h61Var = (h61) qj4Var.b;
        int i = ((mn5) oo3Var.c).a;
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
            T = ((qj4Var.R() & 255) << 16) | ((qj4Var.R() & 255) << 8) | (qj4Var.R() & 255);
            this.c = T;
        } else if (i == 3) {
            T = qj4Var.S();
            this.c = T;
        } else {
            T = qj4Var.T();
            this.c = T;
        }
        if (i > 2) {
            qj4Var.R();
            byte R = qj4Var.R();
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
                    this.g = qj4Var.S();
                    T -= 4;
                    this.c = T;
                }
                if (z3) {
                    qj4Var.R();
                    T--;
                    this.c = T;
                }
                if ((R & b) != 0) {
                    qj4Var.R();
                    this.c = T - 1;
                }
            } else {
                if ((b & R) != 0) {
                    qj4Var.R();
                    T--;
                    this.c = T;
                }
                if (z3) {
                    qj4Var.R();
                    T--;
                    this.c = T;
                }
                if ((R & b2) != 0) {
                    this.g = qj4Var.T();
                    this.c = T - 4;
                }
            }
        }
        this.b = (int) (f99Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", kn5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
