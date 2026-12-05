package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class pn7 extends h36 implements vu4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public pn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object ok1Var;
        rk1 rk1Var;
        gwc gwcVar;
        vgc vgcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        vgc vgcVar2 = vgc.a;
        switch (b) {
            case 0:
                if (yv5.a((String) obj, ((File) serializable).getName())) {
                    jv8 jv8Var = (jv8) obj2;
                    Object d = jv8Var.d(vgcVar2);
                    if (!(d instanceof pk1)) {
                        vgc vgcVar3 = (vgc) d;
                    } else {
                        Object obj3 = ((qk1) u2e.a(new jj1(jv8Var, null, (byte) 2))).a;
                    }
                }
                return vgcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((ka3) serializable).invoke(th2);
                y11 y11Var = (y11) ((s6d) obj2).d;
                y11Var.c(th2, false);
                do {
                    y11Var.getClass();
                    Unsafe unsafe = rx.a;
                    long longVolatile = unsafe.getLongVolatile(y11Var, y11.y);
                    long longVolatile2 = unsafe.getLongVolatile(y11Var, y11.F);
                    if (y11Var.r(longVolatile2, true)) {
                        ok1Var = new ok1(y11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        pk1 pk1Var = qk1.b;
                        if (i < 0) {
                            ct8 ct8Var = a21.k;
                            rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(y11Var, y11.x);
                            while (true) {
                                if (y11Var.s()) {
                                    ok1Var = new ok1(y11Var.k());
                                } else {
                                    long andIncrement = y11.c.getAndIncrement(y11Var);
                                    long j = a21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (rk1Var2.d != j2) {
                                        rk1 h = y11Var.h(j2, rk1Var2);
                                        if (h != null) {
                                            rk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        rk1Var = rk1Var2;
                                    }
                                    ok1Var = y11Var.C(rk1Var, i2, andIncrement, ct8Var);
                                    rk1Var2 = rk1Var;
                                    if (ok1Var == a21.m) {
                                        if (ct8Var instanceof gwc) {
                                            gwcVar = (gwc) ct8Var;
                                        } else {
                                            gwcVar = null;
                                        }
                                        if (gwcVar != null) {
                                            gwcVar.a(rk1Var2, i2);
                                        }
                                        y11Var.F(andIncrement);
                                        rk1Var2.i();
                                    } else if (ok1Var == a21.o) {
                                        if (andIncrement < y11Var.o()) {
                                            rk1Var2.b();
                                        }
                                    } else if (ok1Var != a21.n) {
                                        rk1Var2.b();
                                    } else {
                                        xob.c("unexpected");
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
                        mr2 mr2Var = ((t77) ok1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        mr2Var.P(th);
                        vgcVar = vgcVar2;
                        continue;
                    } else {
                        vgcVar = null;
                        continue;
                    }
                } while (vgcVar != null);
                return vgcVar2;
        }
    }
}
