package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class inc {
    public final jj2 a;
    public final cnc b;
    public final a01 c = new a01();
    public final hr d = new hr();
    public final hr e = new hr();
    public final tw4 f;
    public final dnc g;
    public final gn4 h;
    public long i;
    public long j;
    public long k;
    public poc l;
    public long m;

    public inc(jj2 jj2Var, cnc cncVar, dnc dncVar, gn4 gn4Var) {
        this.a = jj2Var;
        this.b = cncVar;
        this.g = dncVar;
        this.h = gn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = poc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        sr4 sr4Var;
        final jj2 jj2Var = this.a;
        yf3 yf3Var = (yf3) jj2Var.c;
        while (true) {
            tw4 tw4Var = this.f;
            int i = tw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) tw4Var.e)[tw4Var.a];
                Long l = (Long) this.e.m(j4);
                cnc cncVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    cncVar.e(2);
                }
                gn4 gn4Var = this.h;
                gn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = gn4Var.a();
                long j6 = gn4Var.h;
                cnc cncVar2 = this.b;
                a01 a01Var = this.c;
                int a2 = cncVar2.a(j4, j, j2, j5, false, false, a, j6, a01Var);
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
                            xpb.d(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        tw4Var.i();
                        yf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jj2 jj2Var2 = jj2Var;
                                switch (b) {
                                    case 0:
                                        ((yf3) jj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((yf3) jj2Var2.c).i.z();
                                        return;
                                }
                            }
                        });
                        ts6 ts6Var = (ts6) yf3Var.d.remove();
                        ws6 ws6Var = ts6Var.c;
                        es6 es6Var = ts6Var.a;
                        int i2 = ts6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        es6Var.d(i2);
                        Trace.endSection();
                        ws6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = tw4Var.i();
                    poc pocVar = (poc) this.d.m(i3);
                    if (pocVar != null && !pocVar.equals(poc.d) && !pocVar.equals(this.l)) {
                        this.l = pocVar;
                        rr4 rr4Var = new rr4();
                        rr4Var.z = pocVar.a;
                        rr4Var.A = pocVar.b;
                        rr4Var.s = tl7.n("video/raw");
                        jj2Var.b = new sr4(rr4Var);
                        yf3Var.j.execute(new gx2(jj2Var, pocVar, (byte) 29));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = a01Var.b;
                    }
                    long j7 = j3;
                    if (cncVar.e == 3) {
                        z2 = false;
                    }
                    cncVar.e = 3;
                    cncVar.k.getClass();
                    cncVar.g = nkc.T(SystemClock.elapsedRealtime());
                    if (z2 && yf3Var.f != null) {
                        yf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jj2 jj2Var2 = jj2Var;
                                switch (b) {
                                    case 0:
                                        ((yf3) jj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((yf3) jj2Var2.c).i.z();
                                        return;
                                }
                            }
                        });
                    }
                    sr4 sr4Var2 = (sr4) jj2Var.b;
                    if (sr4Var2 == null) {
                        sr4Var = new sr4(new rr4());
                    } else {
                        sr4Var = sr4Var2;
                    }
                    yf3Var.k.b(i3, j7, sr4Var, null);
                    ts6 ts6Var2 = (ts6) yf3Var.d.remove();
                    ts6Var2.c.S0(ts6Var2.a, ts6Var2.b, j7);
                }
            } else {
                pb5.n();
                return;
            }
        }
    }
}
