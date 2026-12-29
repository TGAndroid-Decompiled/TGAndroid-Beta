package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class hj2 extends InputStream {
    public final i93 a;
    public final byte[] b = new byte[1];
    public long c;

    public hj2(i93 i93Var, o93 o93Var) {
        this.a = i93Var;
        try {
            this.c = i93Var.open(o93Var);
        } catch (IOException e) {
            cze.i(e);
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
        i93 i93Var = this.a;
        byte[] bArr = this.b;
        int read = i93Var.read(bArr, 0, 1);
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
