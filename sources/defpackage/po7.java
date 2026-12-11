package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class po7 extends p46 implements dv4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public po7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object wk1Var;
        zk1 zk1Var;
        ywc ywcVar;
        mhc mhcVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        mhc mhcVar2 = mhc.a;
        switch (b) {
            case 0:
                if (fx5.a((String) obj, ((File) serializable).getName())) {
                    kw8 kw8Var = (kw8) obj2;
                    Object d = kw8Var.d(mhcVar2);
                    if (!(d instanceof xk1)) {
                        mhc mhcVar3 = (mhc) d;
                    } else {
                        Object obj3 = ((yk1) l3e.a(new rj1(kw8Var, null, (byte) 2))).a;
                    }
                }
                return mhcVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((sa3) serializable).invoke(th2);
                i21 i21Var = (i21) ((mga) obj2).d;
                i21Var.c(th2, false);
                do {
                    i21Var.getClass();
                    Unsafe unsafe = ay.a;
                    long longVolatile = unsafe.getLongVolatile(i21Var, i21.y);
                    long longVolatile2 = unsafe.getLongVolatile(i21Var, i21.F);
                    if (i21Var.r(longVolatile2, true)) {
                        wk1Var = new wk1(i21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        xk1 xk1Var = yk1.b;
                        if (i < 0) {
                            qv2 qv2Var = k21.k;
                            zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(i21Var, i21.x);
                            while (true) {
                                if (i21Var.s()) {
                                    wk1Var = new wk1(i21Var.k());
                                } else {
                                    long andIncrement = i21.c.getAndIncrement(i21Var);
                                    long j = k21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (zk1Var2.d != j2) {
                                        zk1 h = i21Var.h(j2, zk1Var2);
                                        if (h != null) {
                                            zk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        zk1Var = zk1Var2;
                                    }
                                    wk1Var = i21Var.C(zk1Var, i2, andIncrement, qv2Var);
                                    zk1Var2 = zk1Var;
                                    if (wk1Var == k21.m) {
                                        if (qv2Var instanceof ywc) {
                                            ywcVar = (ywc) qv2Var;
                                        } else {
                                            ywcVar = null;
                                        }
                                        if (ywcVar != null) {
                                            ywcVar.a(zk1Var2, i2);
                                        }
                                        i21Var.F(andIncrement);
                                        zk1Var2.i();
                                    } else if (wk1Var == k21.o) {
                                        if (andIncrement < i21Var.o()) {
                                            zk1Var2.b();
                                        }
                                    } else if (wk1Var != k21.n) {
                                        zk1Var2.b();
                                    } else {
                                        xpb.d("unexpected");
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
                        ur2 ur2Var = ((r87) wk1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        ur2Var.P(th);
                        mhcVar = mhcVar2;
                        continue;
                    } else {
                        mhcVar = null;
                        continue;
                    }
                } while (mhcVar != null);
                return mhcVar2;
        }
    }
}
