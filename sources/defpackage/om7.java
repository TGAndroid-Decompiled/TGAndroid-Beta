package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class om7 extends c26 implements st4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public om7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object bk1Var;
        ek1 ek1Var;
        wtc wtcVar;
        lec lecVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        lec lecVar2 = lec.a;
        switch (b) {
            case 0:
                if (uu5.a((String) obj, ((File) serializable).getName())) {
                    lt8 lt8Var = (lt8) obj2;
                    Object d = lt8Var.d(lecVar2);
                    if (!(d instanceof ck1)) {
                        lec lecVar3 = (lec) d;
                    } else {
                        Object obj3 = ((dk1) f0e.a(new wi1(lt8Var, null, (byte) 2))).a;
                    }
                }
                return lecVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((r93) serializable).invoke(th2);
                l11 l11Var = (l11) ((e4d) obj2).d;
                l11Var.c(th2, false);
                do {
                    l11Var.getClass();
                    Unsafe unsafe = dx.a;
                    long longVolatile = unsafe.getLongVolatile(l11Var, l11.y);
                    long longVolatile2 = unsafe.getLongVolatile(l11Var, l11.F);
                    if (l11Var.r(longVolatile2, true)) {
                        bk1Var = new bk1(l11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        ck1 ck1Var = dk1.b;
                        if (i < 0) {
                            yd3 yd3Var = n11.k;
                            ek1 ek1Var2 = (ek1) unsafe.getObjectVolatile(l11Var, l11.x);
                            while (true) {
                                if (l11Var.s()) {
                                    bk1Var = new bk1(l11Var.k());
                                } else {
                                    long andIncrement = l11.c.getAndIncrement(l11Var);
                                    long j = n11.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (ek1Var2.d != j2) {
                                        ek1 h = l11Var.h(j2, ek1Var2);
                                        if (h != null) {
                                            ek1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        ek1Var = ek1Var2;
                                    }
                                    bk1Var = l11Var.C(ek1Var, i2, andIncrement, yd3Var);
                                    ek1Var2 = ek1Var;
                                    if (bk1Var == n11.m) {
                                        if (yd3Var instanceof wtc) {
                                            wtcVar = (wtc) yd3Var;
                                        } else {
                                            wtcVar = null;
                                        }
                                        if (wtcVar != null) {
                                            wtcVar.a(ek1Var2, i2);
                                        }
                                        l11Var.F(andIncrement);
                                        ek1Var2.i();
                                    } else if (bk1Var == n11.o) {
                                        if (andIncrement < l11Var.o()) {
                                            ek1Var2.b();
                                        }
                                    } else if (bk1Var != n11.n) {
                                        ek1Var2.b();
                                    } else {
                                        rmb.g("unexpected");
                                        bk1Var = null;
                                    }
                                }
                            }
                        }
                        bk1Var = ck1Var;
                    }
                    if (bk1Var instanceof ck1) {
                        bk1Var = null;
                    }
                    if (bk1Var != null) {
                        yq2 yq2Var = ((o67) bk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        yq2Var.P(th);
                        lecVar = lecVar2;
                        continue;
                    } else {
                        lecVar = null;
                        continue;
                    }
                } while (lecVar != null);
                return lecVar2;
        }
    }
}
