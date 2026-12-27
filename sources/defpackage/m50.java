package defpackage;

import java.util.HashMap;
public final class m50 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public m50(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        wde wdeVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                y50 y50Var = (y50) obj;
                if (y50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    y50Var.p = j3;
                    y50Var.r = 0L;
                    y50Var.s = y50.t(j3);
                    y50Var.j();
                    return;
                }
                return;
            case 1:
                y50 y50Var2 = (y50) ((c50) obj).c;
                if (j2 == y50Var2.o) {
                    y50Var2.n = null;
                    y50Var2.p += j;
                    y50Var2.q = 0L;
                    y50Var2.i.removeCallbacks(y50Var2.D);
                    int i = y50Var2.G;
                    if (i == 10) {
                        y50Var2.c();
                        y50Var2.v();
                        y50Var2.m("cancelled");
                        return;
                    } else if (i == 9) {
                        y50Var2.c();
                        y50Var2.v();
                        return;
                    } else if (y50Var2.v) {
                        y50Var2.v = false;
                        y50Var2.j();
                        return;
                    } else if (i == 4) {
                        y50Var2.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((cd2) obj).r0(j2, j);
                return;
            case 3:
                ((nt3) obj).k(j2, Math.max(120L, j - j2));
                return;
            case 4:
                kq7 kq7Var = (kq7) obj;
                fv6 fv6Var = kq7Var.O1;
                HashMap hashMap = kq7Var.Q1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    dq7 dq7Var = (dq7) hashMap.get(str);
                    if (dq7Var != null) {
                        kq7Var.P(dq7Var);
                        kq7Var.P1.remove(dq7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                dq7 dq7Var2 = (dq7) fv6Var.f(j);
                if (dq7Var2 != null) {
                    kq7Var.P(dq7Var2);
                    kq7Var.N1.remove(dq7Var2);
                    fv6Var.l(j);
                    return;
                }
                return;
            default:
                q4f q4fVar = (q4f) obj;
                q4fVar.h = j2;
                q4fVar.n = j;
                za zaVar = q4fVar.a;
                if (zaVar != null && (wdeVar = zaVar.j3) != null && zaVar.K) {
                    wdeVar.O(true);
                    return;
                }
                return;
        }
    }
}
