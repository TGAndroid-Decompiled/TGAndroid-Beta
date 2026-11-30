package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class uh2 extends InputStream {
    public final q73 a;
    public final byte[] b = new byte[1];
    public long c;

    public uh2(q73 q73Var, w73 w73Var) {
        this.a = q73Var;
        try {
            this.c = q73Var.open(w73Var);
        } catch (IOException e) {
            wtb.m(e);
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
        q73 q73Var = this.a;
        byte[] bArr = this.b;
        int read = q73Var.read(bArr, 0, 1);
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
