package defpackage;

import java.io.InputStream;
public final class u93 extends InputStream {
    public final q93 a;
    public final w93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public u93(q93 q93Var, w93 w93Var) {
        this.a = q93Var;
        this.b = w93Var;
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
        p5f.p(!this.e);
        boolean z = this.d;
        q93 q93Var = this.a;
        if (!z) {
            q93Var.open(this.b);
            this.d = true;
        }
        int read = q93Var.read(bArr, i, i2);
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
