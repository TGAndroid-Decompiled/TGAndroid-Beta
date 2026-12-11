package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class kj2 extends InputStream {
    public final o93 a;
    public final byte[] b = new byte[1];
    public long c;

    public kj2(o93 o93Var, u93 u93Var) {
        this.a = o93Var;
        try {
            this.c = o93Var.open(u93Var);
        } catch (IOException e) {
            xpb.f(e);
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
        o93 o93Var = this.a;
        byte[] bArr = this.b;
        int read = o93Var.read(bArr, 0, 1);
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
