package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class cic {
    public final si2 a;
    public final whc b;
    public final rz0 c = new rz0();
    public final ir d = new ir();
    public final ir e = new ir();
    public final mu4 f;
    public final xhc g;
    public final dl4 h;
    public long i;
    public long j;
    public long k;
    public ijc l;
    public long m;

    public cic(si2 si2Var, whc whcVar, xhc xhcVar, dl4 dl4Var) {
        this.a = si2Var;
        this.b = whcVar;
        this.g = xhcVar;
        this.h = dl4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = ijc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        np4 np4Var;
        final si2 si2Var = this.a;
        ze3 ze3Var = (ze3) si2Var.c;
        while (true) {
            mu4 mu4Var = this.f;
            int i = mu4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) mu4Var.e)[mu4Var.a];
                Long l = (Long) this.e.j(j4);
                whc whcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    whcVar.e(2);
                }
                dl4 dl4Var = this.h;
                dl4Var.b(1000 * j4);
                long j5 = this.m;
                long a = dl4Var.a();
                long j6 = dl4Var.h;
                whc whcVar2 = this.b;
                rz0 rz0Var = this.c;
                int a2 = whcVar2.a(j4, j, j2, j5, false, false, a, j6, rz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, rz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            okb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        mu4Var.i();
                        ze3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                si2 si2Var2 = si2Var;
                                switch (b) {
                                    case 0:
                                        ((ze3) si2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((ze3) si2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                        xo6 xo6Var = (xo6) ze3Var.d.remove();
                        ap6 ap6Var = xo6Var.c;
                        ho6 ho6Var = xo6Var.a;
                        int i2 = xo6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        ho6Var.c(i2);
                        Trace.endSection();
                        ap6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = mu4Var.i();
                    ijc ijcVar = (ijc) this.d.j(i3);
                    if (ijcVar != null && !ijcVar.equals(ijc.d) && !ijcVar.equals(this.l)) {
                        this.l = ijcVar;
                        mp4 mp4Var = new mp4();
                        mp4Var.z = ijcVar.a;
                        mp4Var.A = ijcVar.b;
                        mp4Var.s = hi7.n("video/raw");
                        si2Var.b = new np4(mp4Var);
                        ze3Var.j.execute(new ye3(si2Var, ijcVar, (byte) 0));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = rz0Var.b;
                    }
                    long j7 = j3;
                    if (whcVar.e == 3) {
                        z2 = false;
                    }
                    whcVar.e = 3;
                    whcVar.k.getClass();
                    whcVar.g = ifc.T(SystemClock.elapsedRealtime());
                    if (z2 && ze3Var.f != null) {
                        ze3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                si2 si2Var2 = si2Var;
                                switch (b) {
                                    case 0:
                                        ((ze3) si2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((ze3) si2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                    }
                    np4 np4Var2 = (np4) si2Var.b;
                    if (np4Var2 == null) {
                        np4Var = new np4(new mp4());
                    } else {
                        np4Var = np4Var2;
                    }
                    ze3Var.k.b(i3, j7, np4Var, null);
                    xo6 xo6Var2 = (xo6) ze3Var.d.remove();
                    xo6Var2.c.S0(xo6Var2.a, xo6Var2.b, j7);
                }
            } else {
                no5.n();
                return;
            }
        }
    }
}
