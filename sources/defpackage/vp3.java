package defpackage;

import java.io.EOFException;
public final class vp3 implements x6c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(j28 j28Var, int i, int i2) {
        j28Var.O(i);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = f83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, j28 j28Var) {
        ksb.b(this, j28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(jq4 jq4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, w6c w6cVar) {
    }
}
