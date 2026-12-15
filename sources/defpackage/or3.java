package defpackage;

import java.io.EOFException;
public final class or3 implements dcc {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        s68Var.O(i);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = u93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(hs4 hs4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
    }
}
