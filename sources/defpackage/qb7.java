package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class qb7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public qb7(gg7 gg7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = gg7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        yf7 yf7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj;
                bm6 bm6Var = gg7Var.O1;
                HashMap hashMap = gg7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    yf7Var = (yf7) hashMap.get(j2 + "_" + j3);
                } else {
                    yf7Var = (yf7) bm6Var.f(j2);
                }
                if (yf7Var == 0) {
                    yf7Var = new Object();
                    yf7Var.a = j2;
                    yf7Var.b = j3;
                    yf7Var.c = j;
                    yf7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, yf7Var);
                            gg7Var.P1.add(yf7Var);
                        } else {
                            bm6Var.k(j2, yf7Var);
                            gg7Var.N1.add(yf7Var);
                        }
                    }
                }
                yf7Var.e = this.b;
                yf7Var.d = this.d;
                if (z) {
                    gg7Var.P(yf7Var);
                    return;
                }
                return;
            default:
                qab qabVar = (qab) obj;
                if (!qabVar.i) {
                    int i2 = qabVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (qabVar.m == i4) {
                                qabVar.m = -1;
                            }
                            qabVar.A = false;
                            qabVar.q();
                            return;
                        }
                        long j4 = this.e;
                        qabVar.j(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qb7(qab qabVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = qabVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
