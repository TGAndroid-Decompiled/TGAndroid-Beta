package defpackage;

import java.io.InputStream;
public final class mb3 extends InputStream {
    public final ib3 a;
    public final ob3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public mb3(ib3 ib3Var, ob3 ob3Var) {
        this.a = ib3Var;
        this.b = ob3Var;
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
        nif.q(!this.e);
        boolean z = this.d;
        ib3 ib3Var = this.a;
        if (!z) {
            ib3Var.open(this.b);
            this.d = true;
        }
        int read = ib3Var.read(bArr, i, i2);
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
