package defpackage;

import java.io.InputStream;
public final class m93 extends InputStream {
    public final i93 a;
    public final o93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public m93(i93 i93Var, o93 o93Var) {
        this.a = i93Var;
        this.b = o93Var;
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
        wyh.q(!this.e);
        boolean z = this.d;
        i93 i93Var = this.a;
        if (!z) {
            i93Var.open(this.b);
            this.d = true;
        }
        int read = i93Var.read(bArr, i, i2);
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
