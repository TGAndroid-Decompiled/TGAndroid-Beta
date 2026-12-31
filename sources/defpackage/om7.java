package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class om7 extends n26 implements hu4 {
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
        Object kk1Var;
        nk1 nk1Var;
        qxf qxfVar;
        fgf fgfVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        fgf fgfVar2 = fgf.a;
        switch (b) {
            case 0:
                if (lv5.a((String) obj, ((File) serializable).getName())) {
                    vt8 vt8Var = (vt8) obj2;
                    Object d = vt8Var.d(fgfVar2);
                    if (!(d instanceof lk1)) {
                        fgf fgfVar3 = (fgf) d;
                    } else {
                        Object obj3 = ((mk1) v4h.a(new gj1(vt8Var, null, (byte) 2))).a;
                    }
                }
                return fgfVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((x83) serializable).invoke(th2);
                h21 h21Var = (h21) ((r7g) obj2).c;
                h21Var.c(th2, false);
                do {
                    h21Var.getClass();
                    Unsafe unsafe = jy.a;
                    long longVolatile = unsafe.getLongVolatile(h21Var, h21.y);
                    long longVolatile2 = unsafe.getLongVolatile(h21Var, h21.I);
                    if (h21Var.r(longVolatile2, true)) {
                        kk1Var = new kk1(h21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        lk1 lk1Var = mk1.b;
                        if (i < 0) {
                            xt2 xt2Var = j21.k;
                            nk1 nk1Var2 = (nk1) unsafe.getObjectVolatile(h21Var, h21.x);
                            while (true) {
                                if (h21Var.s()) {
                                    kk1Var = new kk1(h21Var.k());
                                } else {
                                    long andIncrement = h21.c.getAndIncrement(h21Var);
                                    long j = j21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (nk1Var2.d != j2) {
                                        nk1 h = h21Var.h(j2, nk1Var2);
                                        if (h != null) {
                                            nk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        nk1Var = nk1Var2;
                                    }
                                    kk1Var = h21Var.C(nk1Var, i2, andIncrement, xt2Var);
                                    nk1Var2 = nk1Var;
                                    if (kk1Var == j21.m) {
                                        if (xt2Var instanceof qxf) {
                                            qxfVar = (qxf) xt2Var;
                                        } else {
                                            qxfVar = null;
                                        }
                                        if (qxfVar != null) {
                                            qxfVar.a(nk1Var2, i2);
                                        }
                                        h21Var.F(andIncrement);
                                        nk1Var2.i();
                                    } else if (kk1Var == j21.o) {
                                        if (andIncrement < h21Var.o()) {
                                            nk1Var2.b();
                                        }
                                    } else if (kk1Var != j21.n) {
                                        nk1Var2.b();
                                    } else {
                                        une.b("unexpected");
                                        kk1Var = null;
                                    }
                                }
                            }
                        }
                        kk1Var = lk1Var;
                    }
                    if (kk1Var instanceof lk1) {
                        kk1Var = null;
                    }
                    if (kk1Var != null) {
                        cq2 cq2Var = ((u67) kk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        cq2Var.P(th);
                        fgfVar = fgfVar2;
                        continue;
                    } else {
                        fgfVar = null;
                        continue;
                    }
                } while (fgfVar != null);
                return fgfVar2;
        }
    }
}
