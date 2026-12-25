package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class am2 extends InputStream {
    public final kc3 a;
    public final byte[] b = new byte[1];
    public long c;

    public am2(kc3 kc3Var, qc3 qc3Var) {
        this.a = kc3Var;
        try {
            this.c = kc3Var.open(qc3Var);
        } catch (IOException e) {
            qac.k(e);
            throw null;
        }
    }

    @Override
    public final int available() {
        return (int) this.c;
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final int read() {
        kc3 kc3Var = this.a;
        byte[] bArr = this.b;
        int read = kc3Var.read(bArr, 0, 1);
        this.c--;
        if (read == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int read = this.a.read(bArr, i, i2);
        this.c -= read;
        return read;
    }
}
