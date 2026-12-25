package defpackage;

import java.io.EOFException;
public final class jv3 implements llc {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        yd8Var.O(i);
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = cc3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(gx4 gx4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
    }
}
