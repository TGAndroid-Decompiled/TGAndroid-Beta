package defpackage;

import java.util.HashMap;
public final class o50 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public o50(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        jtc jtcVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                a60 a60Var = (a60) obj;
                if (a60Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    a60Var.p = j3;
                    a60Var.r = 0L;
                    a60Var.s = a60.t(j3);
                    a60Var.j();
                    return;
                }
                return;
            case 1:
                a60 a60Var2 = (a60) ((e50) obj).c;
                if (j2 == a60Var2.o) {
                    a60Var2.n = null;
                    a60Var2.p += j;
                    a60Var2.q = 0L;
                    a60Var2.i.removeCallbacks(a60Var2.D);
                    int i = a60Var2.G;
                    if (i == 10) {
                        a60Var2.c();
                        a60Var2.v();
                        a60Var2.m("cancelled");
                        return;
                    } else if (i == 9) {
                        a60Var2.c();
                        a60Var2.v();
                        return;
                    } else if (a60Var2.v) {
                        a60Var2.v = false;
                        a60Var2.j();
                        return;
                    } else if (i == 4) {
                        a60Var2.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((id2) obj).q0(j2, j);
                return;
            case 3:
                ((st3) obj).j(j2, Math.max(120L, j - j2));
                return;
            case 4:
                cq7 cq7Var = (cq7) obj;
                jv6 jv6Var = cq7Var.O1;
                HashMap hashMap = cq7Var.Q1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    vp7 vp7Var = (vp7) hashMap.get(str);
                    if (vp7Var != null) {
                        cq7Var.P(vp7Var);
                        cq7Var.P1.remove(vp7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                vp7 vp7Var2 = (vp7) jv6Var.f(j);
                if (vp7Var2 != null) {
                    cq7Var.P(vp7Var2);
                    cq7Var.N1.remove(vp7Var2);
                    jv6Var.l(j);
                    return;
                }
                return;
            default:
                akd akdVar = (akd) obj;
                akdVar.h = j2;
                akdVar.n = j;
                za zaVar = akdVar.a;
                if (zaVar != null && (jtcVar = zaVar.j3) != null && zaVar.K) {
                    jtcVar.O(true);
                    return;
                }
                return;
        }
    }
}
