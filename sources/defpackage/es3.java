package defpackage;

import java.io.EOFException;
public final class es3 implements axe {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        z68Var.O(i);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = z83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(dt4 dt4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
    }
}
