package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class uq7 extends y56 implements xw4 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public uq7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object dl1Var;
        gl1 gl1Var;
        npf npfVar;
        a8f a8fVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        a8f a8fVar2 = a8f.a;
        switch (b) {
            case 0:
                if (vy5.a((String) obj, ((File) serializable).getName())) {
                    vy8 vy8Var = (vy8) obj2;
                    Object d = vy8Var.d(a8fVar2);
                    if (!(d instanceof el1)) {
                        a8f a8fVar3 = (a8f) d;
                    } else {
                        Object obj3 = ((fl1) rwg.a(new xj1(vy8Var, null, (byte) 2))).a;
                    }
                }
                return a8fVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((ma3) serializable).invoke(th2);
                t21 t21Var = (t21) ((zia) obj2).d;
                t21Var.c(th2, false);
                do {
                    t21Var.getClass();
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(t21Var, t21.y);
                    long longVolatile2 = unsafe.getLongVolatile(t21Var, t21.I);
                    if (t21Var.r(longVolatile2, true)) {
                        dl1Var = new dl1(t21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        el1 el1Var = fl1.b;
                        if (i < 0) {
                            mv2 mv2Var = v21.k;
                            gl1 gl1Var2 = (gl1) unsafe.getObjectVolatile(t21Var, t21.x);
                            while (true) {
                                if (t21Var.s()) {
                                    dl1Var = new dl1(t21Var.k());
                                } else {
                                    long andIncrement = t21.c.getAndIncrement(t21Var);
                                    long j = v21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (gl1Var2.d != j2) {
                                        gl1 h = t21Var.h(j2, gl1Var2);
                                        if (h != null) {
                                            gl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        gl1Var = gl1Var2;
                                    }
                                    dl1Var = t21Var.C(gl1Var, i2, andIncrement, mv2Var);
                                    gl1Var2 = gl1Var;
                                    if (dl1Var == v21.m) {
                                        if (mv2Var instanceof npf) {
                                            npfVar = (npf) mv2Var;
                                        } else {
                                            npfVar = null;
                                        }
                                        if (npfVar != null) {
                                            npfVar.a(gl1Var2, i2);
                                        }
                                        t21Var.F(andIncrement);
                                        gl1Var2.i();
                                    } else if (dl1Var == v21.o) {
                                        if (andIncrement < t21Var.o()) {
                                            gl1Var2.b();
                                        }
                                    } else if (dl1Var != v21.n) {
                                        gl1Var2.b();
                                    } else {
                                        rfe.b("unexpected");
                                        dl1Var = null;
                                    }
                                }
                            }
                        }
                        dl1Var = el1Var;
                    }
                    if (dl1Var instanceof el1) {
                        dl1Var = null;
                    }
                    if (dl1Var != null) {
                        sr2 sr2Var = ((ua7) dl1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        sr2Var.P(th);
                        a8fVar = a8fVar2;
                        continue;
                    } else {
                        a8fVar = null;
                        continue;
                    }
                } while (a8fVar != null);
                return a8fVar2;
        }
    }
}
