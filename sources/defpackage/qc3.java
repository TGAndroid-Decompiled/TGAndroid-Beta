package defpackage;

import java.io.InputStream;
public final class qc3 extends InputStream {
    public final mc3 a;
    public final sc3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public qc3(mc3 mc3Var, sc3 sc3Var) {
        this.a = mc3Var;
        this.b = sc3Var;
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
        alf.q(!this.e);
        boolean z = this.d;
        mc3 mc3Var = this.a;
        if (!z) {
            mc3Var.open(this.b);
            this.d = true;
        }
        int read = mc3Var.read(bArr, i, i2);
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
