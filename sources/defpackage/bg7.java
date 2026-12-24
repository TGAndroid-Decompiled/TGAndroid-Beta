package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class bg7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public bg7(pk7 pk7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = pk7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        ik7 ik7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) obj;
                kp6 kp6Var = pk7Var.L1;
                HashMap hashMap = pk7Var.N1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    ik7Var = (ik7) hashMap.get(j2 + "_" + j3);
                } else {
                    ik7Var = (ik7) kp6Var.f(j2);
                }
                if (ik7Var == 0) {
                    ik7Var = new Object();
                    ik7Var.a = j2;
                    ik7Var.b = j3;
                    ik7Var.c = j;
                    ik7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, ik7Var);
                            pk7Var.M1.add(ik7Var);
                        } else {
                            kp6Var.k(j2, ik7Var);
                            pk7Var.K1.add(ik7Var);
                        }
                    }
                }
                ik7Var.e = this.b;
                ik7Var.d = this.d;
                if (z) {
                    pk7Var.P(ik7Var);
                    return;
                }
                return;
            default:
                wjb wjbVar = (wjb) obj;
                if (!wjbVar.i) {
                    int i2 = wjbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (wjbVar.m == i4) {
                                wjbVar.m = -1;
                            }
                            wjbVar.A = false;
                            wjbVar.o();
                            return;
                        }
                        long j4 = this.e;
                        wjbVar.h(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public bg7(wjb wjbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = wjbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
