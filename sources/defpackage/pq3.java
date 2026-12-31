package defpackage;

import java.io.EOFException;
public final class pq3 implements m8f {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(h48 h48Var, int i, int i2) {
        h48Var.O(i);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = l73Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(qq4 qq4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
    }
}
