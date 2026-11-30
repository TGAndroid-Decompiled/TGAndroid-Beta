package defpackage;

import java.io.InputStream;
public final class u73 extends InputStream {
    public final q73 a;
    public final w73 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public u73(q73 q73Var, w73 w73Var) {
        this.a = q73Var;
        this.b = w73Var;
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
        yye.p(!this.e);
        boolean z = this.d;
        q73 q73Var = this.a;
        if (!z) {
            q73Var.open(this.b);
            this.d = true;
        }
        int read = q73Var.read(bArr, i, i2);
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
