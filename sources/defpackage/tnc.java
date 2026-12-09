package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class tnc {
    public final jj2 a;
    public final nnc b;
    public final a01 c = new a01();
    public final hr d = new hr();
    public final hr e = new hr();
    public final vw4 f;
    public final onc g;
    public final hn4 h;
    public long i;
    public long j;
    public long k;
    public zoc l;
    public long m;

    public tnc(jj2 jj2Var, nnc nncVar, onc oncVar, hn4 hn4Var) {
        this.a = jj2Var;
        this.b = nncVar;
        this.g = oncVar;
        this.h = hn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = zoc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        ur4 ur4Var;
        final jj2 jj2Var = this.a;
        zf3 zf3Var = (zf3) jj2Var.c;
        while (true) {
            vw4 vw4Var = this.f;
            int i = vw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) vw4Var.e)[vw4Var.a];
                Long l = (Long) this.e.m(j4);
                nnc nncVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    nncVar.e(2);
                }
                hn4 hn4Var = this.h;
                hn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = hn4Var.a();
                long j6 = hn4Var.h;
                nnc nncVar2 = this.b;
                a01 a01Var = this.c;
                int a2 = nncVar2.a(j4, j, j2, j5, false, false, a, j6, a01Var);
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
                            bqb.d(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        vw4Var.i();
                        zf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jj2 jj2Var2 = jj2Var;
                                switch (b) {
                                    case 0:
                                        ((zf3) jj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((zf3) jj2Var2.c).i.D();
                                        return;
                                }
                            }
                        });
                        us6 us6Var = (us6) zf3Var.d.remove();
                        xs6 xs6Var = us6Var.c;
                        fs6 fs6Var = us6Var.a;
                        int i2 = us6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        fs6Var.d(i2);
                        Trace.endSection();
                        xs6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = vw4Var.i();
                    zoc zocVar = (zoc) this.d.m(i3);
                    if (zocVar != null && !zocVar.equals(zoc.d) && !zocVar.equals(this.l)) {
                        this.l = zocVar;
                        tr4 tr4Var = new tr4();
                        tr4Var.z = zocVar.a;
                        tr4Var.A = zocVar.b;
                        tr4Var.s = gm7.n("video/raw");
                        jj2Var.b = new ur4(tr4Var);
                        zf3Var.j.execute(new ix2(jj2Var, zocVar, (byte) 29));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = a01Var.b;
                    }
                    long j7 = j3;
                    if (nncVar.e == 3) {
                        z2 = false;
                    }
                    nncVar.e = 3;
                    nncVar.k.getClass();
                    nncVar.g = wkc.T(SystemClock.elapsedRealtime());
                    if (z2 && zf3Var.f != null) {
                        zf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jj2 jj2Var2 = jj2Var;
                                switch (b) {
                                    case 0:
                                        ((zf3) jj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((zf3) jj2Var2.c).i.D();
                                        return;
                                }
                            }
                        });
                    }
                    ur4 ur4Var2 = (ur4) jj2Var.b;
                    if (ur4Var2 == null) {
                        ur4Var = new ur4(new tr4());
                    } else {
                        ur4Var = ur4Var2;
                    }
                    zf3Var.k.b(i3, j7, ur4Var, null);
                    us6 us6Var2 = (us6) zf3Var.d.remove();
                    us6Var2.c.S0(us6Var2.a, us6Var2.b, j7);
                }
            } else {
                pb5.o();
                return;
            }
        }
    }
}
