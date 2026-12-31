package defpackage;

import android.content.Context;
import java.io.File;
public final class qr9 implements l25 {
    public volatile st9 a;
    public volatile long b;
    public final boolean c;

    public qr9(st9 st9Var, long j, boolean z) {
        this.a = st9Var;
        this.b = j;
        this.c = z;
    }

    public static qr9 h(z77 z77Var, File file) {
        long j;
        long j2;
        if (z77Var != null && z77Var.u4() && z77Var.I0() != null) {
            long j3 = z77Var.I0().id;
            st9 W1 = z77Var.W1(rt9.a(j3));
            if (W1 != null) {
                long[] jArr = (long[]) rt9.a.get(Long.valueOf(j3));
                if (jArr != null) {
                    j = jArr[1];
                    j2 = 0;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (j <= j2) {
                    j = (long) (z77Var.P0() * 1000.0d);
                }
                qr9 qr9Var = new qr9(W1, j, false);
                if (rt9.a(j3) <= 0) {
                    rt9.b(j3, file, new ag6(qr9Var, z77Var, j3, (byte) 27));
                }
                return qr9Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override
    public final s25 f(Context context, boolean z) {
        return new pr9(this);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
