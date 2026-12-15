package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class pp7 extends o56 implements tv4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public pp7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object zk1Var;
        cl1 cl1Var;
        czc czcVar;
        ojc ojcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        ojc ojcVar2 = ojc.a;
        switch (b) {
            case 0:
                if (ey5.a((String) obj, ((File) serializable).getName())) {
                    ox8 ox8Var = (ox8) obj2;
                    Object d = ox8Var.d(ojcVar2);
                    if (!(d instanceof al1)) {
                        ojc ojcVar3 = (ojc) d;
                    } else {
                        Object obj3 = ((bl1) p5e.a(new uj1(ox8Var, null, (byte) 2))).a;
                    }
                }
                return ojcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((gb3) serializable).invoke(th2);
                i21 i21Var = (i21) ((aia) obj2).d;
                i21Var.c(th2, false);
                do {
                    i21Var.getClass();
                    Unsafe unsafe = cy.a;
                    long longVolatile = unsafe.getLongVolatile(i21Var, i21.y);
                    long longVolatile2 = unsafe.getLongVolatile(i21Var, i21.F);
                    if (i21Var.r(longVolatile2, true)) {
                        zk1Var = new zk1(i21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        al1 al1Var = bl1.b;
                        if (i < 0) {
                            zk9 zk9Var = k21.k;
                            cl1 cl1Var2 = (cl1) unsafe.getObjectVolatile(i21Var, i21.x);
                            while (true) {
                                if (i21Var.s()) {
                                    zk1Var = new zk1(i21Var.k());
                                } else {
                                    long andIncrement = i21.c.getAndIncrement(i21Var);
                                    long j = k21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (cl1Var2.d != j2) {
                                        cl1 h = i21Var.h(j2, cl1Var2);
                                        if (h != null) {
                                            cl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        cl1Var = cl1Var2;
                                    }
                                    zk1Var = i21Var.C(cl1Var, i2, andIncrement, zk9Var);
                                    cl1Var2 = cl1Var;
                                    if (zk1Var == k21.m) {
                                        if (zk9Var instanceof czc) {
                                            czcVar = (czc) zk9Var;
                                        } else {
                                            czcVar = null;
                                        }
                                        if (czcVar != null) {
                                            czcVar.a(cl1Var2, i2);
                                        }
                                        i21Var.F(andIncrement);
                                        cl1Var2.i();
                                    } else if (zk1Var == k21.o) {
                                        if (andIncrement < i21Var.o()) {
                                            cl1Var2.b();
                                        }
                                    } else if (zk1Var != k21.n) {
                                        cl1Var2.b();
                                    } else {
                                        trb.b("unexpected");
                                        zk1Var = null;
                                    }
                                }
                            }
                        }
                        zk1Var = al1Var;
                    }
                    if (zk1Var instanceof al1) {
                        zk1Var = null;
                    }
                    if (zk1Var != null) {
                        gs2 gs2Var = ((q97) zk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        gs2Var.P(th);
                        ojcVar = ojcVar2;
                        continue;
                    } else {
                        ojcVar = null;
                        continue;
                    }
                } while (ojcVar != null);
                return ojcVar2;
        }
    }
}
