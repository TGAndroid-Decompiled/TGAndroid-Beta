package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class op7 extends n56 implements sv4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public op7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object zk1Var;
        cl1 cl1Var;
        azc azcVar;
        mjc mjcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        mjc mjcVar2 = mjc.a;
        switch (b) {
            case 0:
                if (dy5.a((String) obj, ((File) serializable).getName())) {
                    nx8 nx8Var = (nx8) obj2;
                    Object d = nx8Var.d(mjcVar2);
                    if (!(d instanceof al1)) {
                        mjc mjcVar3 = (mjc) d;
                    } else {
                        Object obj3 = ((bl1) n5e.a(new uj1(nx8Var, null, (byte) 2))).a;
                    }
                }
                return mjcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((gb3) serializable).invoke(th2);
                i21 i21Var = (i21) ((zha) obj2).d;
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
                            yk9 yk9Var = k21.k;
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
                                    zk1Var = i21Var.C(cl1Var, i2, andIncrement, yk9Var);
                                    cl1Var2 = cl1Var;
                                    if (zk1Var == k21.m) {
                                        if (yk9Var instanceof azc) {
                                            azcVar = (azc) yk9Var;
                                        } else {
                                            azcVar = null;
                                        }
                                        if (azcVar != null) {
                                            azcVar.a(cl1Var2, i2);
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
                                        prb.b("unexpected");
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
                        gs2 gs2Var = ((p97) zk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        gs2Var.P(th);
                        mjcVar = mjcVar2;
                        continue;
                    } else {
                        mjcVar = null;
                        continue;
                    }
                } while (mjcVar != null);
                return mjcVar2;
        }
    }
}
