package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class dn7 extends w26 implements lu4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public dn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object ok1Var;
        rk1 rk1Var;
        quc qucVar;
        ffc ffcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        ffc ffcVar2 = ffc.a;
        switch (b) {
            case 0:
                if (ov5.a((String) obj, ((File) serializable).getName())) {
                    au8 au8Var = (au8) obj2;
                    Object d = au8Var.d(ffcVar2);
                    if (!(d instanceof pk1)) {
                        ffc ffcVar3 = (ffc) d;
                    } else {
                        Object obj3 = ((qk1) e1e.a(new jj1(au8Var, null, (byte) 2))).a;
                    }
                }
                return ffcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((ka3) serializable).invoke(th2);
                x11 x11Var = (x11) ((c5d) obj2).d;
                x11Var.c(th2, false);
                do {
                    x11Var.getClass();
                    Unsafe unsafe = qx.a;
                    long longVolatile = unsafe.getLongVolatile(x11Var, x11.y);
                    long longVolatile2 = unsafe.getLongVolatile(x11Var, x11.F);
                    if (x11Var.r(longVolatile2, true)) {
                        ok1Var = new ok1(x11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        pk1 pk1Var = qk1.b;
                        if (i < 0) {
                            hu5 hu5Var = z11.k;
                            rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(x11Var, x11.x);
                            while (true) {
                                if (x11Var.s()) {
                                    ok1Var = new ok1(x11Var.k());
                                } else {
                                    long andIncrement = x11.c.getAndIncrement(x11Var);
                                    long j = z11.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (rk1Var2.d != j2) {
                                        rk1 h = x11Var.h(j2, rk1Var2);
                                        if (h != null) {
                                            rk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        rk1Var = rk1Var2;
                                    }
                                    ok1Var = x11Var.C(rk1Var, i2, andIncrement, hu5Var);
                                    rk1Var2 = rk1Var;
                                    if (ok1Var == z11.m) {
                                        if (hu5Var instanceof quc) {
                                            qucVar = (quc) hu5Var;
                                        } else {
                                            qucVar = null;
                                        }
                                        if (qucVar != null) {
                                            qucVar.a(rk1Var2, i2);
                                        }
                                        x11Var.F(andIncrement);
                                        rk1Var2.i();
                                    } else if (ok1Var == z11.o) {
                                        if (andIncrement < x11Var.o()) {
                                            rk1Var2.b();
                                        }
                                    } else if (ok1Var != z11.n) {
                                        rk1Var2.b();
                                    } else {
                                        jnb.g("unexpected");
                                        ok1Var = null;
                                    }
                                }
                            }
                        }
                        ok1Var = pk1Var;
                    }
                    if (ok1Var instanceof pk1) {
                        ok1Var = null;
                    }
                    if (ok1Var != null) {
                        lr2 lr2Var = ((h77) ok1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        lr2Var.P(th);
                        ffcVar = ffcVar2;
                        continue;
                    } else {
                        ffcVar = null;
                        continue;
                    }
                } while (ffcVar != null);
                return ffcVar2;
        }
    }
}
