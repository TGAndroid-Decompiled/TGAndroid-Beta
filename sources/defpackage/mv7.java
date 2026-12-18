package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class mv7 extends va6 implements xz4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public mv7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object vl1Var;
        yl1 yl1Var;
        n9d n9dVar;
        fsc fscVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        fsc fscVar2 = fsc.a;
        switch (b) {
            case 0:
                if (j36.a((String) obj, ((File) serializable).getName())) {
                    i49 i49Var = (i49) obj2;
                    Object d = i49Var.d(fscVar2);
                    if (!(d instanceof wl1)) {
                        fsc fscVar3 = (fsc) d;
                    } else {
                        Object obj3 = ((xl1) ige.a(new ok1(i49Var, null, (byte) 2))).a;
                    }
                }
                return fscVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((mc3) serializable).invoke(th2);
                a31 a31Var = (a31) ((zjd) obj2).d;
                a31Var.c(th2, false);
                do {
                    a31Var.getClass();
                    Unsafe unsafe = ey.a;
                    long longVolatile = unsafe.getLongVolatile(a31Var, a31.y);
                    long longVolatile2 = unsafe.getLongVolatile(a31Var, a31.I);
                    if (a31Var.r(longVolatile2, true)) {
                        vl1Var = new vl1(a31Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        wl1 wl1Var = xl1.b;
                        if (i < 0) {
                            cv3 cv3Var = c31.k;
                            yl1 yl1Var2 = (yl1) unsafe.getObjectVolatile(a31Var, a31.x);
                            while (true) {
                                if (a31Var.s()) {
                                    vl1Var = new vl1(a31Var.k());
                                } else {
                                    long andIncrement = a31.c.getAndIncrement(a31Var);
                                    long j = c31.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (yl1Var2.d != j2) {
                                        yl1 h = a31Var.h(j2, yl1Var2);
                                        if (h != null) {
                                            yl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        yl1Var = yl1Var2;
                                    }
                                    vl1Var = a31Var.C(yl1Var, i2, andIncrement, cv3Var);
                                    yl1Var2 = yl1Var;
                                    if (vl1Var == c31.m) {
                                        if (cv3Var instanceof n9d) {
                                            n9dVar = (n9d) cv3Var;
                                        } else {
                                            n9dVar = null;
                                        }
                                        if (n9dVar != null) {
                                            n9dVar.a(yl1Var2, i2);
                                        }
                                        a31Var.F(andIncrement);
                                        yl1Var2.i();
                                    } else if (vl1Var == c31.o) {
                                        if (andIncrement < a31Var.o()) {
                                            yl1Var2.b();
                                        }
                                    } else if (vl1Var != c31.n) {
                                        yl1Var2.b();
                                    } else {
                                        wzb.b("unexpected");
                                        vl1Var = null;
                                    }
                                }
                            }
                        }
                        vl1Var = wl1Var;
                    }
                    if (vl1Var instanceof wl1) {
                        vl1Var = null;
                    }
                    if (vl1Var != null) {
                        lt2 lt2Var = ((if7) vl1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        lt2Var.P(th);
                        fscVar = fscVar2;
                        continue;
                    } else {
                        fscVar = null;
                        continue;
                    }
                } while (fscVar != null);
                return fscVar2;
        }
    }
}
