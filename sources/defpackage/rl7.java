package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class rl7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public rl7(kq7 kq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = kq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        dq7 dq7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj;
                fv6 fv6Var = kq7Var.O1;
                HashMap hashMap = kq7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    dq7Var = (dq7) hashMap.get(j2 + "_" + j3);
                } else {
                    dq7Var = (dq7) fv6Var.f(j2);
                }
                if (dq7Var == 0) {
                    dq7Var = new Object();
                    dq7Var.a = j2;
                    dq7Var.b = j3;
                    dq7Var.c = j;
                    dq7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, dq7Var);
                            kq7Var.P1.add(dq7Var);
                        } else {
                            fv6Var.k(j2, dq7Var);
                            kq7Var.N1.add(dq7Var);
                        }
                    }
                }
                dq7Var.e = this.b;
                dq7Var.d = this.d;
                if (z) {
                    kq7Var.P(dq7Var);
                    return;
                }
                return;
            default:
                jrb jrbVar = (jrb) obj;
                if (!jrbVar.i) {
                    int i2 = jrbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (jrbVar.m == i4) {
                                jrbVar.m = -1;
                            }
                            jrbVar.A = false;
                            jrbVar.o();
                            return;
                        }
                        long j4 = this.e;
                        jrbVar.h(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rl7(jrb jrbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = jrbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
