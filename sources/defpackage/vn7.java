package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class vn7 extends m36 implements av4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public vn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object uk1Var;
        xk1 xk1Var;
        nwc nwcVar;
        chc chcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        chc chcVar2 = chc.a;
        switch (b) {
            case 0:
                if (dw5.a((String) obj, ((File) serializable).getName())) {
                    ov8 ov8Var = (ov8) obj2;
                    Object d = ov8Var.d(chcVar2);
                    if (!(d instanceof vk1)) {
                        chc chcVar3 = (chc) d;
                    } else {
                        Object obj3 = ((wk1) z2e.a(new pj1(ov8Var, null, (byte) 2))).a;
                    }
                }
                return chcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((pa3) serializable).invoke(th2);
                d21 d21Var = (d21) ((z6d) obj2).d;
                d21Var.c(th2, false);
                do {
                    d21Var.getClass();
                    Unsafe unsafe = wx.a;
                    long longVolatile = unsafe.getLongVolatile(d21Var, d21.y);
                    long longVolatile2 = unsafe.getLongVolatile(d21Var, d21.F);
                    if (d21Var.r(longVolatile2, true)) {
                        uk1Var = new uk1(d21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        vk1 vk1Var = wk1.b;
                        if (i < 0) {
                            xu5 xu5Var = f21.k;
                            xk1 xk1Var2 = (xk1) unsafe.getObjectVolatile(d21Var, d21.x);
                            while (true) {
                                if (d21Var.s()) {
                                    uk1Var = new uk1(d21Var.k());
                                } else {
                                    long andIncrement = d21.c.getAndIncrement(d21Var);
                                    long j = f21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (xk1Var2.d != j2) {
                                        xk1 h = d21Var.h(j2, xk1Var2);
                                        if (h != null) {
                                            xk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        xk1Var = xk1Var2;
                                    }
                                    uk1Var = d21Var.C(xk1Var, i2, andIncrement, xu5Var);
                                    xk1Var2 = xk1Var;
                                    if (uk1Var == f21.m) {
                                        if (xu5Var instanceof nwc) {
                                            nwcVar = (nwc) xu5Var;
                                        } else {
                                            nwcVar = null;
                                        }
                                        if (nwcVar != null) {
                                            nwcVar.a(xk1Var2, i2);
                                        }
                                        d21Var.F(andIncrement);
                                        xk1Var2.i();
                                    } else if (uk1Var == f21.o) {
                                        if (andIncrement < d21Var.o()) {
                                            xk1Var2.b();
                                        }
                                    } else if (uk1Var != f21.n) {
                                        xk1Var2.b();
                                    } else {
                                        fpb.c("unexpected");
                                        uk1Var = null;
                                    }
                                }
                            }
                        }
                        uk1Var = vk1Var;
                    }
                    if (uk1Var instanceof vk1) {
                        uk1Var = null;
                    }
                    if (uk1Var != null) {
                        qr2 qr2Var = ((z77) uk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        qr2Var.P(th);
                        chcVar = chcVar2;
                        continue;
                    } else {
                        chcVar = null;
                        continue;
                    }
                } while (chcVar != null);
                return chcVar2;
        }
    }
}
