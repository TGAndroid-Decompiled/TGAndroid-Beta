package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class clc {
    public final bj2 a;
    public final wkc b;
    public final qz0 c = new qz0();
    public final vq d = new vq();
    public final vq e = new vq();
    public final dw4 f;
    public final xkc g;
    public final sm4 h;
    public long i;
    public long j;
    public long k;
    public imc l;
    public long m;

    public clc(bj2 bj2Var, wkc wkcVar, xkc xkcVar, sm4 sm4Var) {
        this.a = bj2Var;
        this.b = wkcVar;
        this.g = xkcVar;
        this.h = sm4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = imc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        er4 er4Var;
        final bj2 bj2Var = this.a;
        qf3 qf3Var = (qf3) bj2Var.c;
        while (true) {
            dw4 dw4Var = this.f;
            int i = dw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) dw4Var.e)[dw4Var.a];
                Long l = (Long) this.e.m(j4);
                wkc wkcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    wkcVar.e(2);
                }
                sm4 sm4Var = this.h;
                sm4Var.b(1000 * j4);
                long j5 = this.m;
                long a = sm4Var.a();
                long j6 = sm4Var.h;
                wkc wkcVar2 = this.b;
                qz0 qz0Var = this.c;
                int a2 = wkcVar2.a(j4, j, j2, j5, false, false, a, j6, qz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, qz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            knb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        dw4Var.i();
                        qf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                bj2 bj2Var2 = bj2Var;
                                switch (b) {
                                    case 0:
                                        ((qf3) bj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((qf3) bj2Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                        yq6 yq6Var = (yq6) qf3Var.d.remove();
                        br6 br6Var = yq6Var.c;
                        jq6 jq6Var = yq6Var.a;
                        int i2 = yq6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        jq6Var.c(i2);
                        Trace.endSection();
                        br6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = dw4Var.i();
                    imc imcVar = (imc) this.d.m(i3);
                    if (imcVar != null && !imcVar.equals(imc.d) && !imcVar.equals(this.l)) {
                        this.l = imcVar;
                        dr4 dr4Var = new dr4();
                        dr4Var.z = imcVar.a;
                        dr4Var.A = imcVar.b;
                        dr4Var.s = jk7.n("video/raw");
                        bj2Var.b = new er4(dr4Var);
                        qf3Var.j.execute(new zw2(bj2Var, imcVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = qz0Var.b;
                    }
                    long j7 = j3;
                    if (wkcVar.e == 3) {
                        z2 = false;
                    }
                    wkcVar.e = 3;
                    wkcVar.k.getClass();
                    wkcVar.g = hic.T(SystemClock.elapsedRealtime());
                    if (z2 && qf3Var.f != null) {
                        qf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                bj2 bj2Var2 = bj2Var;
                                switch (b) {
                                    case 0:
                                        ((qf3) bj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((qf3) bj2Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                    }
                    er4 er4Var2 = (er4) bj2Var.b;
                    if (er4Var2 == null) {
                        er4Var = new er4(new dr4());
                    } else {
                        er4Var = er4Var2;
                    }
                    qf3Var.k.b(i3, j7, er4Var, null);
                    yq6 yq6Var2 = (yq6) qf3Var.d.remove();
                    yq6Var2.c.S0(yq6Var2.a, yq6Var2.b, j7);
                }
            } else {
                w95.o();
                return;
            }
        }
    }
}
