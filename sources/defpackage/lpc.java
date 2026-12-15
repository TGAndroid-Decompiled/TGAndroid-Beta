package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class lpc {
    public final vj2 a;
    public final fpc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final jx4 f;
    public final gpc g;
    public final xn4 h;
    public long i;
    public long j;
    public long k;
    public sqc l;
    public long m;

    public lpc(vj2 vj2Var, fpc fpcVar, gpc gpcVar, xn4 xn4Var) {
        this.a = vj2Var;
        this.b = fpcVar;
        this.g = gpcVar;
        this.h = xn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = sqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        is4 is4Var;
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            jx4 jx4Var = this.f;
            int i = jx4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) jx4Var.e)[jx4Var.a];
                Long l = (Long) this.e.m(j4);
                fpc fpcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    fpcVar.e(2);
                }
                xn4 xn4Var = this.h;
                xn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = xn4Var.a();
                long j6 = xn4Var.h;
                fpc fpcVar2 = this.b;
                a01 a01Var = this.c;
                int a2 = fpcVar2.a(j4, j, j2, j5, false, false, a, j6, a01Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, a01Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            trb.b(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        jx4Var.i();
                        lg3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vj2 vj2Var2 = vj2Var;
                                switch (b) {
                                    case 0:
                                        ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((lg3) vj2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                        rt6 rt6Var = (rt6) lg3Var.d.remove();
                        ut6 ut6Var = rt6Var.c;
                        ct6 ct6Var = rt6Var.a;
                        int i2 = rt6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        ct6Var.k(i2);
                        Trace.endSection();
                        ut6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = jx4Var.i();
                    sqc sqcVar = (sqc) this.d.m(i3);
                    if (sqcVar != null && !sqcVar.equals(sqc.d) && !sqcVar.equals(this.l)) {
                        this.l = sqcVar;
                        hs4 hs4Var = new hs4();
                        hs4Var.z = sqcVar.a;
                        hs4Var.A = sqcVar.b;
                        hs4Var.s = um7.n("video/raw");
                        vj2Var.b = new is4(hs4Var);
                        lg3Var.j.execute(new ty2(vj2Var, sqcVar, (byte) 27));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = a01Var.b;
                    }
                    long j7 = j3;
                    if (fpcVar.e == 3) {
                        z2 = false;
                    }
                    fpcVar.e = 3;
                    fpcVar.k.getClass();
                    fpcVar.g = pmc.T(SystemClock.elapsedRealtime());
                    if (z2 && lg3Var.f != null) {
                        lg3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vj2 vj2Var2 = vj2Var;
                                switch (b) {
                                    case 0:
                                        ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((lg3) vj2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                    }
                    is4 is4Var2 = (is4) vj2Var.b;
                    if (is4Var2 == null) {
                        is4Var = new is4(new hs4());
                    } else {
                        is4Var = is4Var2;
                    }
                    lg3Var.k.b(i3, j7, is4Var, null);
                    rt6 rt6Var2 = (rt6) lg3Var.d.remove();
                    rt6Var2.c.S0(rt6Var2.a, rt6Var2.b, j7);
                }
            } else {
                h95.p();
                return;
            }
        }
    }
}
