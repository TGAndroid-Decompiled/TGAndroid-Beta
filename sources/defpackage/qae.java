package defpackage;
public final class qae {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(z5e z5eVar, y5e y5eVar) {
        if (this.c > 0) {
            z5eVar.a(this.d, this.e, this.f, this.g, y5eVar);
            this.c = 0;
        }
    }

    public final void b(z5e z5eVar, long j, int i, int i2, int i3, y5e y5eVar) {
        boolean z;
        if (this.g <= i2 + i3) {
            z = true;
        } else {
            z = false;
        }
        i4h.p("TrueHD chunk samples must be contiguous in the sample queue.", z);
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
                a(z5eVar, y5eVar);
            }
        }
    }

    public final void c(nf4 nf4Var) {
        char c;
        if (!this.b) {
            int i = 0;
            byte[] bArr = this.a;
            nf4Var.b(0, 10, bArr);
            nf4Var.s();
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
