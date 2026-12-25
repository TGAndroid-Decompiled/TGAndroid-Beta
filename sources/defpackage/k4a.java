package defpackage;

import android.content.Context;
import java.io.File;
public final class k4a implements k95 {
    public volatile n6a a;
    public volatile long b;
    public final boolean c;

    public k4a(n6a n6aVar, long j, boolean z) {
        this.a = n6aVar;
        this.b = j;
        this.c = z;
    }

    public static k4a h(qh7 qh7Var, File file) {
        long j;
        long j2;
        if (qh7Var != null && qh7Var.s4() && qh7Var.I0() != null) {
            long j3 = qh7Var.I0().id;
            n6a V1 = qh7Var.V1(m6a.a(j3));
            if (V1 != null) {
                long[] jArr = (long[]) m6a.a.get(Long.valueOf(j3));
                if (jArr != null) {
                    j = jArr[1];
                    j2 = 0;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (j <= j2) {
                    j = (long) (qh7Var.P0() * 1000.0d);
                }
                k4a k4aVar = new k4a(V1, j, false);
                if (m6a.a(j3) <= 0) {
                    m6a.b(j3, file, new dp6(k4aVar, qh7Var, j3, (byte) 26));
                }
                return k4aVar;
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
    public final r95 f(Context context, boolean z) {
        return new j4a(this);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
