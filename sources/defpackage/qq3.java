package defpackage;

import java.io.EOFException;
public final class qq3 implements v7c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        d38Var.O(i);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = y83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, d38 d38Var) {
        utb.b(this, d38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(dr4 dr4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
    }
}
