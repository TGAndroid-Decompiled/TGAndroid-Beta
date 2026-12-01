package defpackage;

import java.io.InputStream;
public final class r83 extends InputStream {
    public final n83 a;
    public final t83 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public r83(n83 n83Var, t83 t83Var) {
        this.a = n83Var;
        this.b = t83Var;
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
        x1f.p(!this.e);
        boolean z = this.d;
        n83 n83Var = this.a;
        if (!z) {
            n83Var.open(this.b);
            this.d = true;
        }
        int read = n83Var.read(bArr, i, i2);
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
