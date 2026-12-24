package defpackage;

import java.io.InputStream;
public final class ba3 extends InputStream {
    public final x93 a;
    public final da3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public ba3(x93 x93Var, da3 da3Var) {
        this.a = x93Var;
        this.b = da3Var;
    }

    @Override
    public final void close() {
        if (!this.e) {
            this.a.close();
            this.e = true;
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        vaf.p(!this.e);
        boolean z = this.d;
        x93 x93Var = this.a;
        if (!z) {
            x93Var.open(this.b);
            this.d = true;
        }
        int read = x93Var.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        return read;
    }

    @Override
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override
    public final int read() {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
