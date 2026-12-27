package defpackage;

import java.io.EOFException;
public final class fv3 implements z5e {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        te8Var.O(i);
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = wb3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(cx4 cx4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
    }
}
