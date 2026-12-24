package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
public final class bm7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long h;
    public final Object n;

    public bm7(pq7 pq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = pq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        iq7 iq7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) obj;
                mv6 mv6Var = pq7Var.O1;
                HashMap hashMap = pq7Var.Q1;
                long j3 = this.e;
                int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i != 0) {
                    iq7Var = (iq7) hashMap.get(j2 + "_" + j3);
                } else {
                    iq7Var = (iq7) mv6Var.f(j2);
                }
                if (iq7Var == 0) {
                    iq7Var = new Object();
                    iq7Var.a = j2;
                    iq7Var.b = j3;
                    iq7Var.c = j;
                    iq7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (i != 0) {
                            hashMap.put(j2 + "_" + j3, iq7Var);
                            pq7Var.P1.add(iq7Var);
                        } else {
                            mv6Var.k(j2, iq7Var);
                            pq7Var.N1.add(iq7Var);
                        }
                    }
                }
                iq7Var.e = this.b;
                iq7Var.d = this.d;
                if (z) {
                    pq7Var.P(iq7Var);
                    return;
                }
                return;
            default:
                qrb qrbVar = (qrb) obj;
                if (!qrbVar.i) {
                    int i2 = qrbVar.h;
                    int i3 = this.b;
                    if (i3 == i2) {
                        int i4 = this.d;
                        if (z) {
                            if (qrbVar.m == i4) {
                                qrbVar.m = -1;
                            }
                            qrbVar.A = false;
                            qrbVar.o();
                            return;
                        }
                        long j4 = this.e;
                        qrbVar.h(i4, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public bm7(qrb qrbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = qrbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}
