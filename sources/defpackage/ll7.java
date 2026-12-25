package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class ll7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public ll7(cq7 cq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = cq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        vp7 vp7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) obj;
                jv6 jv6Var = cq7Var.O1;
                HashMap hashMap = cq7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    vp7Var = (vp7) hashMap.get(j2 + "_" + j3);
                } else {
                    vp7Var = (vp7) jv6Var.f(j2);
                }
                if (vp7Var == 0) {
                    vp7Var = new Object();
                    vp7Var.a = j2;
                    vp7Var.b = j3;
                    vp7Var.c = j;
                    vp7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, vp7Var);
                            cq7Var.P1.add(vp7Var);
                        } else {
                            jv6Var.k(j2, vp7Var);
                            cq7Var.N1.add(vp7Var);
                        }
                    }
                }
                vp7Var.e = this.b;
                vp7Var.d = this.d;
                if (z) {
                    cq7Var.P(vp7Var);
                    return;
                }
                return;
            default:
                rqb rqbVar = (rqb) obj;
                if (!rqbVar.i) {
                    int i2 = rqbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (rqbVar.m == i4) {
                                rqbVar.m = -1;
                            }
                            rqbVar.A = false;
                            rqbVar.o();
                            return;
                        }
                        long j4 = this.e;
                        rqbVar.h(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ll7(rqb rqbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = rqbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
