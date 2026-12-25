package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class jw7 extends ac6 implements a15 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public jw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object rm1Var;
        um1 um1Var;
        pad padVar;
        etc etcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        etc etcVar2 = etc.a;
        switch (b) {
            case 0:
                if (n46.a((String) obj, ((File) serializable).getName())) {
                    y49 y49Var = (y49) obj2;
                    Object d = y49Var.d(etcVar2);
                    if (!(d instanceof sm1)) {
                        etc etcVar3 = (etc) d;
                    } else {
                        Object obj3 = ((tm1) she.a(new ll1(y49Var, null, (byte) 2))).a;
                    }
                }
                return etcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((od3) serializable).invoke(th2);
                y31 y31Var = (y31) ((fld) obj2).d;
                y31Var.c(th2, false);
                do {
                    y31Var.getClass();
                    Unsafe unsafe = ez.a;
                    long longVolatile = unsafe.getLongVolatile(y31Var, y31.y);
                    long longVolatile2 = unsafe.getLongVolatile(y31Var, y31.I);
                    if (y31Var.r(longVolatile2, true)) {
                        rm1Var = new rm1(y31Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        sm1 sm1Var = tm1.b;
                        if (i < 0) {
                            a36 a36Var = a41.k;
                            um1 um1Var2 = (um1) unsafe.getObjectVolatile(y31Var, y31.x);
                            while (true) {
                                if (y31Var.s()) {
                                    rm1Var = new rm1(y31Var.k());
                                } else {
                                    long andIncrement = y31.c.getAndIncrement(y31Var);
                                    long j = a41.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (um1Var2.d != j2) {
                                        um1 h = y31Var.h(j2, um1Var2);
                                        if (h != null) {
                                            um1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        um1Var = um1Var2;
                                    }
                                    rm1Var = y31Var.C(um1Var, i2, andIncrement, a36Var);
                                    um1Var2 = um1Var;
                                    if (rm1Var == a41.m) {
                                        if (a36Var instanceof pad) {
                                            padVar = (pad) a36Var;
                                        } else {
                                            padVar = null;
                                        }
                                        if (padVar != null) {
                                            padVar.a(um1Var2, i2);
                                        }
                                        y31Var.F(andIncrement);
                                        um1Var2.i();
                                    } else if (rm1Var == a41.o) {
                                        if (andIncrement < y31Var.o()) {
                                            um1Var2.b();
                                        }
                                    } else if (rm1Var != a41.n) {
                                        um1Var2.b();
                                    } else {
                                        qac.g("unexpected");
                                        rm1Var = null;
                                    }
                                }
                            }
                        }
                        rm1Var = sm1Var;
                    }
                    if (rm1Var instanceof sm1) {
                        rm1Var = null;
                    }
                    if (rm1Var != null) {
                        mu2 mu2Var = ((gg7) rm1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        mu2Var.P(th);
                        etcVar = etcVar2;
                        continue;
                    } else {
                        etcVar = null;
                        continue;
                    }
                } while (etcVar != null);
                return etcVar2;
        }
    }
}
