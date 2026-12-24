package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class tq7 extends c66 implements aw4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public tq7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object wk1Var;
        zk1 zk1Var;
        l2d l2dVar;
        emc emcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        emc emcVar2 = emc.a;
        switch (b) {
            case 0:
                if (ry5.a((String) obj, ((File) serializable).getName())) {
                    fz8 fz8Var = (fz8) obj2;
                    Object d = fz8Var.d(emcVar2);
                    if (!(d instanceof xk1)) {
                        emc emcVar3 = (emc) d;
                    } else {
                        Object obj3 = ((yk1) s8e.a(new rj1(fz8Var, null, (byte) 2))).a;
                    }
                }
                return emcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((bb3) serializable).invoke(th2);
                f21 f21Var = (f21) ((yja) obj2).d;
                f21Var.c(th2, false);
                do {
                    f21Var.getClass();
                    Unsafe unsafe = cy.a;
                    long longVolatile = unsafe.getLongVolatile(f21Var, f21.y);
                    long longVolatile2 = unsafe.getLongVolatile(f21Var, f21.F);
                    if (f21Var.r(longVolatile2, true)) {
                        wk1Var = new wk1(f21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        xk1 xk1Var = yk1.b;
                        if (i < 0) {
                            kf3 kf3Var = h21.k;
                            zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(f21Var, f21.x);
                            while (true) {
                                if (f21Var.s()) {
                                    wk1Var = new wk1(f21Var.k());
                                } else {
                                    long andIncrement = f21.c.getAndIncrement(f21Var);
                                    long j = h21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (zk1Var2.d != j2) {
                                        zk1 h = f21Var.h(j2, zk1Var2);
                                        if (h != null) {
                                            zk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        zk1Var = zk1Var2;
                                    }
                                    wk1Var = f21Var.C(zk1Var, i2, andIncrement, kf3Var);
                                    zk1Var2 = zk1Var;
                                    if (wk1Var == h21.m) {
                                        if (kf3Var instanceof l2d) {
                                            l2dVar = (l2d) kf3Var;
                                        } else {
                                            l2dVar = null;
                                        }
                                        if (l2dVar != null) {
                                            l2dVar.a(zk1Var2, i2);
                                        }
                                        f21Var.F(andIncrement);
                                        zk1Var2.i();
                                    } else if (wk1Var == h21.o) {
                                        if (andIncrement < f21Var.o()) {
                                            zk1Var2.b();
                                        }
                                    } else if (wk1Var != h21.n) {
                                        zk1Var2.b();
                                    } else {
                                        cub.b("unexpected");
                                        wk1Var = null;
                                    }
                                }
                            }
                        }
                        wk1Var = xk1Var;
                    }
                    if (wk1Var instanceof xk1) {
                        wk1Var = null;
                    }
                    if (wk1Var != null) {
                        es2 es2Var = ((ua7) wk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        es2Var.P(th);
                        emcVar = emcVar2;
                        continue;
                    } else {
                        emcVar = null;
                        continue;
                    }
                } while (emcVar != null);
                return emcVar2;
        }
    }
}
