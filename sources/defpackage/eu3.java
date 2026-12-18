package defpackage;

import java.io.EOFException;
public final class eu3 implements rkc {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        jd8Var.O(i);
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = ab3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(ew4 ew4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
    }
}
