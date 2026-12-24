package defpackage;

import java.io.EOFException;
public final class sr3 implements wec {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        m88Var.O(i);
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = p93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(is4 is4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
    }
}
