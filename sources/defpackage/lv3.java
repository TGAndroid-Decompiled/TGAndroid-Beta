package defpackage;

import java.io.EOFException;
public final class lv3 implements vmc {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        ye8Var.O(i);
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = ec3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(ix4 ix4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
    }
}
