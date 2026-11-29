package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class ti2 extends InputStream {
    public final p83 a;
    public final byte[] b = new byte[1];
    public long c;

    public ti2(p83 p83Var, v83 v83Var) {
        this.a = p83Var;
        try {
            this.c = p83Var.open(v83Var);
        } catch (IOException e) {
            okb.i(e);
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
        p83 p83Var = this.a;
        byte[] bArr = this.b;
        int read = p83Var.read(bArr, 0, 1);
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
