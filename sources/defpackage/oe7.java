package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class oe7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public oe7(gj7 gj7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = gj7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        zi7 zi7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj;
                xo6 xo6Var = gj7Var.O1;
                HashMap hashMap = gj7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    zi7Var = (zi7) hashMap.get(j2 + "_" + j3);
                } else {
                    zi7Var = (zi7) xo6Var.f(j2);
                }
                if (zi7Var == 0) {
                    zi7Var = new Object();
                    zi7Var.a = j2;
                    zi7Var.b = j3;
                    zi7Var.c = j;
                    zi7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, zi7Var);
                            gj7Var.P1.add(zi7Var);
                        } else {
                            xo6Var.k(j2, zi7Var);
                            gj7Var.N1.add(zi7Var);
                        }
                    }
                }
                zi7Var.e = this.b;
                zi7Var.d = this.d;
                if (z) {
                    gj7Var.P(zi7Var);
                    return;
                }
                return;
            default:
                zfb zfbVar = (zfb) obj;
                if (!zfbVar.i) {
                    int i2 = zfbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (zfbVar.m == i4) {
                                zfbVar.m = -1;
                            }
                            zfbVar.A = false;
                            zfbVar.o();
                            return;
                        }
                        long j4 = this.e;
                        zfbVar.h(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public oe7(zfb zfbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = zfbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
