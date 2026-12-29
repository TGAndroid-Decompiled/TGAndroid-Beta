package defpackage;

import java.io.EOFException;
public final class fs3 implements e0f {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(r88 r88Var, int i, int i2) {
        r88Var.O(i);
    }

    @Override
    public final int c(a93 a93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = a93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(et4 et4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
    }
}
