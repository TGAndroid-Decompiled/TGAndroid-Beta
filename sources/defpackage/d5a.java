package defpackage;

import android.content.Context;
import java.io.File;
public final class d5a implements g95 {
    public volatile g7a a;
    public volatile long b;
    public final boolean c;

    public d5a(g7a g7aVar, long j, boolean z) {
        this.a = g7aVar;
        this.b = j;
        this.c = z;
    }

    public static d5a h(vh7 vh7Var, File file) {
        long j;
        long j2;
        if (vh7Var != null && vh7Var.s4() && vh7Var.I0() != null) {
            long j3 = vh7Var.I0().id;
            g7a V1 = vh7Var.V1(f7a.a(j3));
            if (V1 != null) {
                long[] jArr = (long[]) f7a.a.get(Long.valueOf(j3));
                if (jArr != null) {
                    j = jArr[1];
                    j2 = 0;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (j <= j2) {
                    j = (long) (vh7Var.P0() * 1000.0d);
                }
                d5a d5aVar = new d5a(V1, j, false);
                if (f7a.a(j3) <= 0) {
                    f7a.b(j3, file, new zo6(d5aVar, vh7Var, j3, (byte) 26));
                }
                return d5aVar;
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
    public final n95 f(Context context, boolean z) {
        return new c5a(this);
    }

    @Override
    public final long g(long j) {
        return j;
    }
}
