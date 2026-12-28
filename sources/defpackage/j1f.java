package defpackage;
public final class j1f {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(axe axeVar, zwe zweVar) {
        if (this.c > 0) {
            axeVar.a(this.d, this.e, this.f, this.g, zweVar);
            this.c = 0;
        }
    }

    public final void b(axe axeVar, long j, int i, int i2, int i3, zwe zweVar) {
        boolean z;
        if (this.g <= i2 + i3) {
            z = true;
        } else {
            z = false;
        }
        evh.p("TrueHD chunk samples must be contiguous in the sample queue.", z);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(axeVar, zweVar);
            }
        }
    }

    public final void c(xb4 xb4Var) {
        char c;
        if (!this.b) {
            int i = 0;
            byte[] bArr = this.a;
            xb4Var.e(0, 10, bArr);
            xb4Var.t();
            if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
                byte b = bArr[7];
                if ((b & 254) == 186) {
                    if ((b & 255) == 187) {
                        i = 1;
                    }
                    if (i != 0) {
                        c = '\t';
                    } else {
                        c = '\b';
                    }
                    i = 40 << ((bArr[c] >> 4) & 7);
                }
            }
            if (i == 0) {
                return;
            }
            this.b = true;
        }
    }
}
