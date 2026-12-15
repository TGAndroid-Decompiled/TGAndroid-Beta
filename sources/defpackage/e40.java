package defpackage;

import java.util.HashMap;
public final class e40 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public e40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        vjc vjcVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                q40 q40Var = (q40) obj;
                if (q40Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    q40Var.p = j3;
                    q40Var.r = 0L;
                    q40Var.s = q40.t(j3);
                    q40Var.j();
                    return;
                }
                return;
            case 1:
                q40 q40Var2 = (q40) ((t30) obj).c;
                if (j2 == q40Var2.o) {
                    q40Var2.n = null;
                    q40Var2.p += j;
                    q40Var2.q = 0L;
                    q40Var2.i.removeCallbacks(q40Var2.D);
                    int i = q40Var2.G;
                    if (i == 10) {
                        q40Var2.c();
                        q40Var2.v();
                        q40Var2.m("cancelled");
                        return;
                    } else if (i == 9) {
                        q40Var2.c();
                        q40Var2.v();
                        return;
                    } else if (q40Var2.v) {
                        q40Var2.v = false;
                        q40Var2.j();
                        return;
                    } else if (i == 4) {
                        q40Var2.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((fb2) obj).k0(j2, j);
                return;
            case 3:
                ((zp3) obj).j(j2, Math.max(120L, j - j2));
                return;
            case 4:
                oj7 oj7Var = (oj7) obj;
                wo6 wo6Var = oj7Var.L1;
                HashMap hashMap = oj7Var.N1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    gj7 gj7Var = (gj7) hashMap.get(str);
                    if (gj7Var != null) {
                        oj7Var.P(gj7Var);
                        oj7Var.M1.remove(gj7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                gj7 gj7Var2 = (gj7) wo6Var.f(j);
                if (gj7Var2 != null) {
                    oj7Var.P(gj7Var2);
                    oj7Var.K1.remove(gj7Var2);
                    wo6Var.l(j);
                    return;
                }
                return;
            default:
                o8d o8dVar = (o8d) obj;
                o8dVar.h = j2;
                o8dVar.n = j;
                za zaVar = o8dVar.a;
                if (zaVar != null && (vjcVar = zaVar.h3) != null && zaVar.H) {
                    vjcVar.O(true);
                    return;
                }
                return;
        }
    }
}
