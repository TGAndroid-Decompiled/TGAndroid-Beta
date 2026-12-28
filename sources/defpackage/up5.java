package defpackage;

import java.io.EOFException;
public final class up5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public up5(bl2 bl2Var) {
        int m2;
        byte b;
        byte b2;
        boolean z;
        boolean z2;
        bb9 bb9Var = (bb9) bl2Var.b;
        long j = bb9Var.b;
        mk4 mk4Var = (mk4) bl2Var.d;
        b71 b71Var = (b71) mk4Var.a;
        int i = ((wp5) bl2Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = b71Var.read(bArr, i2, 3 - i2);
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
                int read2 = b71Var.read(bArr2, i3, 4 - i3);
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
            m2 = ((mk4Var.c2() & 255) << 16) | ((mk4Var.c2() & 255) << 8) | (mk4Var.c2() & 255);
            this.c = m2;
        } else if (i == 3) {
            m2 = mk4Var.j2();
            this.c = m2;
        } else {
            m2 = mk4Var.m2();
            this.c = m2;
        }
        if (i > 2) {
            mk4Var.c2();
            byte c2 = mk4Var.c2();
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
            if ((b4 & c2) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if ((b3 & c2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            boolean z3 = (b5 & c2) != 0;
            this.f = z3;
            if (i == 3) {
                if (z) {
                    this.g = mk4Var.j2();
                    m2 -= 4;
                    this.c = m2;
                }
                if (z3) {
                    mk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b) != 0) {
                    mk4Var.c2();
                    this.c = m2 - 1;
                }
            } else {
                if ((b & c2) != 0) {
                    mk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if (z3) {
                    mk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b2) != 0) {
                    this.g = mk4Var.m2();
                    this.c = m2 - 4;
                }
            }
        }
        this.b = (int) (bb9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", up5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
