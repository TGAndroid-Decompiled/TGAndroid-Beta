package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class vf7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public vf7(mk7 mk7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = mk7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        ek7 ek7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj;
                sp6 sp6Var = mk7Var.O1;
                HashMap hashMap = mk7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    ek7Var = (ek7) hashMap.get(j2 + "_" + j3);
                } else {
                    ek7Var = (ek7) sp6Var.f(j2);
                }
                if (ek7Var == 0) {
                    ek7Var = new Object();
                    ek7Var.a = j2;
                    ek7Var.b = j3;
                    ek7Var.c = j;
                    ek7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, ek7Var);
                            mk7Var.P1.add(ek7Var);
                        } else {
                            sp6Var.k(j2, ek7Var);
                            mk7Var.N1.add(ek7Var);
                        }
                    }
                }
                ek7Var.e = this.b;
                ek7Var.d = this.d;
                if (z) {
                    mk7Var.P(ek7Var);
                    return;
                }
                return;
            default:
                uhb uhbVar = (uhb) obj;
                if (!uhbVar.i) {
                    int i2 = uhbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (uhbVar.m == i4) {
                                uhbVar.m = -1;
                            }
                            uhbVar.A = false;
                            uhbVar.q();
                            return;
                        }
                        long j4 = this.e;
                        uhbVar.j(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vf7(uhb uhbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = uhbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
