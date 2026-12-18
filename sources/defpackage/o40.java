package defpackage;

import java.util.HashMap;
public final class o40 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public o40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        ksc kscVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                a50 a50Var = (a50) obj;
                if (a50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    a50Var.p = j3;
                    a50Var.r = 0L;
                    a50Var.s = a50.t(j3);
                    a50Var.j();
                    return;
                }
                return;
            case 1:
                a50 a50Var2 = (a50) ((d40) obj).c;
                if (j2 == a50Var2.o) {
                    a50Var2.n = null;
                    a50Var2.p += j;
                    a50Var2.q = 0L;
                    a50Var2.i.removeCallbacks(a50Var2.D);
                    int i = a50Var2.G;
                    if (i == 10) {
                        a50Var2.c();
                        a50Var2.v();
                        a50Var2.m("cancelled");
                        return;
                    } else if (i == 9) {
                        a50Var2.c();
                        a50Var2.v();
                        return;
                    } else if (a50Var2.v) {
                        a50Var2.v = false;
                        a50Var2.j();
                        return;
                    } else if (i == 4) {
                        a50Var2.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((ic2) obj).q0(j2, j);
                return;
            case 3:
                ((ns3) obj).j(j2, Math.max(120L, j - j2));
                return;
            case 4:
                ep7 ep7Var = (ep7) obj;
                cu6 cu6Var = ep7Var.O1;
                HashMap hashMap = ep7Var.Q1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    xo7 xo7Var = (xo7) hashMap.get(str);
                    if (xo7Var != null) {
                        ep7Var.P(xo7Var);
                        ep7Var.P1.remove(xo7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                xo7 xo7Var2 = (xo7) cu6Var.f(j);
                if (xo7Var2 != null) {
                    ep7Var.P(xo7Var2);
                    ep7Var.N1.remove(xo7Var2);
                    cu6Var.l(j);
                    return;
                }
                return;
            default:
                uid uidVar = (uid) obj;
                uidVar.h = j2;
                uidVar.n = j;
                za zaVar = uidVar.a;
                if (zaVar != null && (kscVar = zaVar.k3) != null && zaVar.K) {
                    kscVar.O(true);
                    return;
                }
                return;
        }
    }
}
