package defpackage;

import android.content.Context;
import java.io.File;
public final class px9 implements f55 {
    public volatile qz9 a;
    public volatile long b;
    public final boolean c;

    public px9(qz9 qz9Var, long j, boolean z) {
        this.a = qz9Var;
        this.b = j;
        this.c = z;
    }

    public static px9 h(dc7 dc7Var, File file) {
        long j;
        long j2;
        if (dc7Var != null && dc7Var.u4() && dc7Var.I0() != null) {
            long j3 = dc7Var.I0().id;
            qz9 W1 = dc7Var.W1(pz9.a(j3));
            if (W1 != null) {
                long[] jArr = (long[]) pz9.a.get(Long.valueOf(j3));
                if (jArr != null) {
                    j = jArr[1];
                    j2 = 0;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (j <= j2) {
                    j = (long) (dc7Var.P0() * 1000.0d);
                }
                px9 px9Var = new px9(W1, j, false);
                if (pz9.a(j3) <= 0) {
                    pz9.b(j3, file, new oj6(px9Var, dc7Var, j3, (byte) 27));
                }
                return px9Var;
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
    public final m55 f(Context context, boolean z) {
        return new ox9(this);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
