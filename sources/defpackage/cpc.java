package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class cpc {
    public final vj2 a;
    public final woc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final gx4 f;
    public final xoc g;
    public final un4 h;
    public long i;
    public long j;
    public long k;
    public iqc l;
    public long m;

    public cpc(vj2 vj2Var, woc wocVar, xoc xocVar, un4 un4Var) {
        this.a = vj2Var;
        this.b = wocVar;
        this.g = xocVar;
        this.h = un4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = iqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        fs4 fs4Var;
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            gx4 gx4Var = this.f;
            int i = gx4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) gx4Var.e)[gx4Var.a];
                Long l = (Long) this.e.m(j4);
                woc wocVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    wocVar.e(2);
                }
                un4 un4Var = this.h;
                un4Var.b(1000 * j4);
                long j5 = this.m;
                long a = un4Var.a();
                long j6 = un4Var.h;
                woc wocVar2 = this.b;
                a01 a01Var = this.c;
                int a2 = wocVar2.a(j4, j, j2, j5, false, false, a, j6, a01Var);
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
                            irb.b(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        gx4Var.i();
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
                        ot6 ot6Var = (ot6) lg3Var.d.remove();
                        rt6 rt6Var = ot6Var.c;
                        zs6 zs6Var = ot6Var.a;
                        int i2 = ot6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        zs6Var.k(i2);
                        Trace.endSection();
                        rt6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = gx4Var.i();
                    iqc iqcVar = (iqc) this.d.m(i3);
                    if (iqcVar != null && !iqcVar.equals(iqc.d) && !iqcVar.equals(this.l)) {
                        this.l = iqcVar;
                        es4 es4Var = new es4();
                        es4Var.z = iqcVar.a;
                        es4Var.A = iqcVar.b;
                        es4Var.s = qm7.n("video/raw");
                        vj2Var.b = new fs4(es4Var);
                        lg3Var.j.execute(new ty2(vj2Var, iqcVar, (byte) 27));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = a01Var.b;
                    }
                    long j7 = j3;
                    if (wocVar.e == 3) {
                        z2 = false;
                    }
                    wocVar.e = 3;
                    wocVar.k.getClass();
                    wocVar.g = gmc.T(SystemClock.elapsedRealtime());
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
                    fs4 fs4Var2 = (fs4) vj2Var.b;
                    if (fs4Var2 == null) {
                        fs4Var = new fs4(new es4());
                    } else {
                        fs4Var = fs4Var2;
                    }
                    lg3Var.k.b(i3, j7, fs4Var, null);
                    ot6 ot6Var2 = (ot6) lg3Var.d.remove();
                    ot6Var2.c.S0(ot6Var2.a, ot6Var2.b, j7);
                }
            } else {
                e95.p();
                return;
            }
        }
    }
}
