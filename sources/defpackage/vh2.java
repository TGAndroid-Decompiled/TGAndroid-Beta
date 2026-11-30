package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class vh2 extends InputStream {
    public final t73 a;
    public final byte[] b = new byte[1];
    public long c;

    public vh2(t73 t73Var, z73 z73Var) {
        this.a = t73Var;
        try {
            this.c = t73Var.open(z73Var);
        } catch (IOException e) {
            llb.h(e);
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
        t73 t73Var = this.a;
        byte[] bArr = this.b;
        int read = t73Var.read(bArr, 0, 1);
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
