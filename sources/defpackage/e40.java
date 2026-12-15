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
        tjc tjcVar;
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
                mj7 mj7Var = (mj7) obj;
                uo6 uo6Var = mj7Var.L1;
                HashMap hashMap = mj7Var.N1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    ej7 ej7Var = (ej7) hashMap.get(str);
                    if (ej7Var != null) {
                        mj7Var.P(ej7Var);
                        mj7Var.M1.remove(ej7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                ej7 ej7Var2 = (ej7) uo6Var.f(j);
                if (ej7Var2 != null) {
                    mj7Var.P(ej7Var2);
                    mj7Var.K1.remove(ej7Var2);
                    uo6Var.l(j);
                    return;
                }
                return;
            default:
                m8d m8dVar = (m8d) obj;
                m8dVar.h = j2;
                m8dVar.n = j;
                za zaVar = m8dVar.a;
                if (zaVar != null && (tjcVar = zaVar.h3) != null && zaVar.H) {
                    tjcVar.O(true);
                    return;
                }
                return;
        }
    }
}
