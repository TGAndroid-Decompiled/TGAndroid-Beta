package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class ssc {
    public final a57 a;
    public final msc b;
    public final wz0 c = new wz0();
    public final ir d = new ir();
    public final ir e = new ir();
    public final qx4 f;
    public final nsc g;
    public final un4 h;
    public long i;
    public long j;
    public long k;
    public buc l;
    public long m;

    public ssc(a57 a57Var, msc mscVar, nsc nscVar, un4 un4Var) {
        this.a = a57Var;
        this.b = mscVar;
        this.g = nscVar;
        this.h = un4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = buc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        is4 is4Var;
        final a57 a57Var = this.a;
        ig3 ig3Var = (ig3) a57Var.c;
        while (true) {
            qx4 qx4Var = this.f;
            int i = qx4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) qx4Var.e)[qx4Var.a];
                Long l = (Long) this.e.m(j4);
                msc mscVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    mscVar.e(2);
                }
                un4 un4Var = this.h;
                un4Var.b(1000 * j4);
                long j5 = this.m;
                long a = un4Var.a();
                long j6 = un4Var.h;
                msc mscVar2 = this.b;
                wz0 wz0Var = this.c;
                int a2 = mscVar2.a(j4, j, j2, j5, false, false, a, j6, wz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, wz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            cub.b(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        qx4Var.i();
                        ig3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                a57 a57Var2 = a57Var;
                                switch (b) {
                                    case 0:
                                        ((ig3) a57Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((ig3) a57Var2.c).i.r();
                                        return;
                                }
                            }
                        });
                        uu6 uu6Var = (uu6) ig3Var.d.remove();
                        xu6 xu6Var = uu6Var.c;
                        gu6 gu6Var = uu6Var.a;
                        int i2 = uu6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        gu6Var.g(i2);
                        Trace.endSection();
                        xu6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = qx4Var.i();
                    buc bucVar = (buc) this.d.m(i3);
                    if (bucVar != null && !bucVar.equals(buc.d) && !bucVar.equals(this.l)) {
                        this.l = bucVar;
                        hs4 hs4Var = new hs4();
                        hs4Var.z = bucVar.a;
                        hs4Var.A = bucVar.b;
                        hs4Var.s = yn7.n("video/raw");
                        a57Var.b = new is4(hs4Var);
                        ig3Var.j.execute(new qy2(a57Var, bucVar, (byte) 27));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = wz0Var.b;
                    }
                    long j7 = j3;
                    if (mscVar.e == 3) {
                        z2 = false;
                    }
                    mscVar.e = 3;
                    mscVar.k.getClass();
                    mscVar.g = spc.T(SystemClock.elapsedRealtime());
                    if (z2 && ig3Var.f != null) {
                        ig3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                a57 a57Var2 = a57Var;
                                switch (b) {
                                    case 0:
                                        ((ig3) a57Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((ig3) a57Var2.c).i.r();
                                        return;
                                }
                            }
                        });
                    }
                    is4 is4Var2 = (is4) a57Var.b;
                    if (is4Var2 == null) {
                        is4Var = new is4(new hs4());
                    } else {
                        is4Var = is4Var2;
                    }
                    ig3Var.k.b(i3, j7, is4Var, null);
                    uu6 uu6Var2 = (uu6) ig3Var.d.remove();
                    uu6Var2.c.S0(uu6Var2.a, uu6Var2.b, j7);
                }
            } else {
                ad5.n();
                return;
            }
        }
    }
}
