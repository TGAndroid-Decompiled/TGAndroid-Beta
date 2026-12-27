package defpackage;

import java.io.InputStream;
public final class ic3 extends InputStream {
    public final ec3 a;
    public final kc3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public ic3(ec3 ec3Var, kc3 kc3Var) {
        this.a = ec3Var;
        this.b = kc3Var;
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
        i4h.q(!this.e);
        boolean z = this.d;
        ec3 ec3Var = this.a;
        if (!z) {
            ec3Var.open(this.b);
            this.d = true;
        }
        int read = ec3Var.read(bArr, i, i2);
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
