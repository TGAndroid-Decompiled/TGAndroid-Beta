package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class bj2 extends InputStream {
    public final g93 a;
    public final byte[] b = new byte[1];
    public long c;

    public bj2(g93 g93Var, m93 m93Var) {
        this.a = g93Var;
        try {
            this.c = g93Var.open(m93Var);
        } catch (IOException e) {
            xob.d(e);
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
        g93 g93Var = this.a;
        byte[] bArr = this.b;
        int read = g93Var.read(bArr, 0, 1);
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
