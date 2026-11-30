package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class mk7 extends c06 implements rs4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public mk7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object pj1Var;
        sj1 sj1Var;
        hrc hrcVar;
        xbc xbcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        xbc xbcVar2 = xbc.a;
        switch (b) {
            case 0:
                if (us5.a((String) obj, ((File) serializable).getName())) {
                    yq8 yq8Var = (yq8) obj2;
                    Object d = yq8Var.d(xbcVar2);
                    if (!(d instanceof qj1)) {
                        xbc xbcVar3 = (xbc) d;
                    } else {
                        Object obj3 = ((rj1) vwd.a(new ki1(yq8Var, null, (byte) 2))).a;
                    }
                }
                return xbcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((u83) serializable).invoke(th2);
                a11 a11Var = (a11) ((i1d) obj2).d;
                a11Var.c(th2, false);
                do {
                    a11Var.getClass();
                    Unsafe unsafe = ex.a;
                    long longVolatile = unsafe.getLongVolatile(a11Var, a11.y);
                    long longVolatile2 = unsafe.getLongVolatile(a11Var, a11.F);
                    if (a11Var.r(longVolatile2, true)) {
                        pj1Var = new pj1(a11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        qj1 qj1Var = rj1.b;
                        if (i < 0) {
                            px5 px5Var = c11.k;
                            sj1 sj1Var2 = (sj1) unsafe.getObjectVolatile(a11Var, a11.x);
                            while (true) {
                                if (a11Var.s()) {
                                    pj1Var = new pj1(a11Var.k());
                                } else {
                                    long andIncrement = a11.c.getAndIncrement(a11Var);
                                    long j = c11.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (sj1Var2.d != j2) {
                                        sj1 h = a11Var.h(j2, sj1Var2);
                                        if (h != null) {
                                            sj1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        sj1Var = sj1Var2;
                                    }
                                    pj1Var = a11Var.C(sj1Var, i2, andIncrement, px5Var);
                                    sj1Var2 = sj1Var;
                                    if (pj1Var == c11.m) {
                                        if (px5Var instanceof hrc) {
                                            hrcVar = (hrc) px5Var;
                                        } else {
                                            hrcVar = null;
                                        }
                                        if (hrcVar != null) {
                                            hrcVar.a(sj1Var2, i2);
                                        }
                                        a11Var.F(andIncrement);
                                        sj1Var2.i();
                                    } else if (pj1Var == c11.o) {
                                        if (andIncrement < a11Var.o()) {
                                            sj1Var2.b();
                                        }
                                    } else if (pj1Var != c11.n) {
                                        sj1Var2.b();
                                    } else {
                                        wtb.i("unexpected");
                                        pj1Var = null;
                                    }
                                }
                            }
                        }
                        pj1Var = qj1Var;
                    }
                    if (pj1Var instanceof qj1) {
                        pj1Var = null;
                    }
                    if (pj1Var != null) {
                        eq2 eq2Var = ((o47) pj1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        eq2Var.P(th);
                        xbcVar = xbcVar2;
                        continue;
                    } else {
                        xbcVar = null;
                        continue;
                    }
                } while (xbcVar != null);
                return xbcVar2;
        }
    }
}
