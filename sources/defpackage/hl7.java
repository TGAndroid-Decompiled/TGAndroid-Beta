package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class hl7 extends x06 implements ws4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public hl7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object nk1Var;
        qk1 qk1Var;
        rrc rrcVar;
        icc iccVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        icc iccVar2 = icc.a;
        switch (b) {
            case 0:
                if (pt5.a((String) obj, ((File) serializable).getName())) {
                    gr8 gr8Var = (gr8) obj2;
                    Object d = gr8Var.d(iccVar2);
                    if (!(d instanceof ok1)) {
                        icc iccVar3 = (icc) d;
                    } else {
                        Object obj3 = ((pk1) pxd.a(new ij1(gr8Var, null, (byte) 2))).a;
                    }
                }
                return iccVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((t93) serializable).invoke(th2);
                z11 z11Var = (z11) ((t1d) obj2).d;
                z11Var.c(th2, false);
                do {
                    z11Var.getClass();
                    Unsafe unsafe = fy.a;
                    long longVolatile = unsafe.getLongVolatile(z11Var, z11.y);
                    long longVolatile2 = unsafe.getLongVolatile(z11Var, z11.F);
                    if (z11Var.r(longVolatile2, true)) {
                        nk1Var = new nk1(z11Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        ok1 ok1Var = pk1.b;
                        if (i < 0) {
                            ky5 ky5Var = b21.k;
                            qk1 qk1Var2 = (qk1) unsafe.getObjectVolatile(z11Var, z11.x);
                            while (true) {
                                if (z11Var.s()) {
                                    nk1Var = new nk1(z11Var.k());
                                } else {
                                    long andIncrement = z11.c.getAndIncrement(z11Var);
                                    long j = b21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (qk1Var2.d != j2) {
                                        qk1 h = z11Var.h(j2, qk1Var2);
                                        if (h != null) {
                                            qk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        qk1Var = qk1Var2;
                                    }
                                    nk1Var = z11Var.C(qk1Var, i2, andIncrement, ky5Var);
                                    qk1Var2 = qk1Var;
                                    if (nk1Var == b21.m) {
                                        if (ky5Var instanceof rrc) {
                                            rrcVar = (rrc) ky5Var;
                                        } else {
                                            rrcVar = null;
                                        }
                                        if (rrcVar != null) {
                                            rrcVar.a(qk1Var2, i2);
                                        }
                                        z11Var.F(andIncrement);
                                        qk1Var2.i();
                                    } else if (nk1Var == b21.o) {
                                        if (andIncrement < z11Var.o()) {
                                            qk1Var2.b();
                                        }
                                    } else if (nk1Var != b21.n) {
                                        qk1Var2.b();
                                    } else {
                                        okb.g("unexpected");
                                        nk1Var = null;
                                    }
                                }
                            }
                        }
                        nk1Var = ok1Var;
                    }
                    if (nk1Var instanceof ok1) {
                        nk1Var = null;
                    }
                    if (nk1Var != null) {
                        br2 br2Var = ((i57) nk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        br2Var.P(th);
                        iccVar = iccVar2;
                        continue;
                    } else {
                        iccVar = null;
                        continue;
                    }
                } while (iccVar != null);
                return iccVar2;
        }
    }
}
