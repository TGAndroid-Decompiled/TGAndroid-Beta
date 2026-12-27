package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class tw7 extends vb6 implements w05 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public tw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object nm1Var;
        qm1 qm1Var;
        gve gveVar;
        rde rdeVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        rde rdeVar2 = rde.a;
        switch (b) {
            case 0:
                if (i46.a((String) obj, ((File) serializable).getName())) {
                    s59 s59Var = (s59) obj2;
                    Object d = s59Var.d(rdeVar2);
                    if (!(d instanceof om1)) {
                        rde rdeVar3 = (rde) d;
                    } else {
                        Object obj3 = ((pm1) h2g.a(new hl1(s59Var, null, (byte) 2))).a;
                    }
                }
                return rdeVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((id3) serializable).invoke(th2);
                u31 u31Var = (u31) ((ira) obj2).d;
                u31Var.c(th2, false);
                do {
                    u31Var.getClass();
                    Unsafe unsafe = cz.a;
                    long longVolatile = unsafe.getLongVolatile(u31Var, u31.y);
                    long longVolatile2 = unsafe.getLongVolatile(u31Var, u31.I);
                    if (u31Var.r(longVolatile2, true)) {
                        nm1Var = new nm1(u31Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        om1 om1Var = pm1.b;
                        if (i < 0) {
                            dy2 dy2Var = w31.k;
                            qm1 qm1Var2 = (qm1) unsafe.getObjectVolatile(u31Var, u31.x);
                            while (true) {
                                if (u31Var.s()) {
                                    nm1Var = new nm1(u31Var.k());
                                } else {
                                    long andIncrement = u31.c.getAndIncrement(u31Var);
                                    long j = w31.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (qm1Var2.d != j2) {
                                        qm1 h = u31Var.h(j2, qm1Var2);
                                        if (h != null) {
                                            qm1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        qm1Var = qm1Var2;
                                    }
                                    nm1Var = u31Var.C(qm1Var, i2, andIncrement, dy2Var);
                                    qm1Var2 = qm1Var;
                                    if (nm1Var == w31.m) {
                                        if (dy2Var instanceof gve) {
                                            gveVar = (gve) dy2Var;
                                        } else {
                                            gveVar = null;
                                        }
                                        if (gveVar != null) {
                                            gveVar.a(qm1Var2, i2);
                                        }
                                        u31Var.F(andIncrement);
                                        qm1Var2.i();
                                    } else if (nm1Var == w31.o) {
                                        if (andIncrement < u31Var.o()) {
                                            qm1Var2.b();
                                        }
                                    } else if (nm1Var != w31.n) {
                                        qm1Var2.b();
                                    } else {
                                        dld.b("unexpected");
                                        nm1Var = null;
                                    }
                                }
                            }
                        }
                        nm1Var = om1Var;
                    }
                    if (nm1Var instanceof om1) {
                        nm1Var = null;
                    }
                    if (nm1Var != null) {
                        gu2 gu2Var = ((mg7) nm1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        gu2Var.P(th);
                        rdeVar = rdeVar2;
                        continue;
                    } else {
                        rdeVar = null;
                        continue;
                    }
                } while (rdeVar != null);
                return rdeVar2;
        }
    }
}
