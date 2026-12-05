package defpackage;

import java.io.EOFException;
public final class rq3 implements j9c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        l48Var.O(i);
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
    public final void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(mr4 mr4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
    }
}
