package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class en7 extends y26 implements nu4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public en7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object pk1Var;
        sk1 sk1Var;
        ruc rucVar;
        gfc gfcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        gfc gfcVar2 = gfc.a;
        switch (b) {
            case 0:
                if (qv5.a((String) obj, ((File) serializable).getName())) {
                    bu8 bu8Var = (bu8) obj2;
                    Object d = bu8Var.d(gfcVar2);
                    if (!(d instanceof qk1)) {
                        gfc gfcVar3 = (gfc) d;
                    } else {
                        Object obj3 = ((rk1) e1e.a(new kj1(bu8Var, null, (byte) 2))).a;
                    }
                }
                return gfcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((la3) serializable).invoke(th2);
                y11 y11Var = (y11) ((d5d) obj2).d;
                y11Var.c(th2, false);
                do {
                    y11Var.getClass();
                    Unsafe unsafe = rx.a;
                    long longVolatile = unsafe.getLongVolatile(y11Var, y11.y);
                    long longVolatile2 = unsafe.getLongVolatile(y11Var, y11.F);
                    if (y11Var.r(longVolatile2, true)) {
                        pk1Var = new pk1(y11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        qk1 qk1Var = rk1.b;
                        if (i < 0) {
                            ju5 ju5Var = a21.k;
                            sk1 sk1Var2 = (sk1) unsafe.getObjectVolatile(y11Var, y11.x);
                            while (true) {
                                if (y11Var.s()) {
                                    pk1Var = new pk1(y11Var.k());
                                } else {
                                    long andIncrement = y11.c.getAndIncrement(y11Var);
                                    long j = a21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (sk1Var2.d != j2) {
                                        sk1 h = y11Var.h(j2, sk1Var2);
                                        if (h != null) {
                                            sk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        sk1Var = sk1Var2;
                                    }
                                    pk1Var = y11Var.C(sk1Var, i2, andIncrement, ju5Var);
                                    sk1Var2 = sk1Var;
                                    if (pk1Var == a21.m) {
                                        if (ju5Var instanceof ruc) {
                                            rucVar = (ruc) ju5Var;
                                        } else {
                                            rucVar = null;
                                        }
                                        if (rucVar != null) {
                                            rucVar.a(sk1Var2, i2);
                                        }
                                        y11Var.F(andIncrement);
                                        sk1Var2.i();
                                    } else if (pk1Var == a21.o) {
                                        if (andIncrement < y11Var.o()) {
                                            sk1Var2.b();
                                        }
                                    } else if (pk1Var != a21.n) {
                                        sk1Var2.b();
                                    } else {
                                        knb.g("unexpected");
                                        pk1Var = null;
                                    }
                                }
                            }
                        }
                        pk1Var = qk1Var;
                    }
                    if (pk1Var instanceof qk1) {
                        pk1Var = null;
                    }
                    if (pk1Var != null) {
                        mr2 mr2Var = ((j77) pk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        mr2Var.P(th);
                        gfcVar = gfcVar2;
                        continue;
                    } else {
                        gfcVar = null;
                        continue;
                    }
                } while (gfcVar != null);
                return gfcVar2;
        }
    }
}
