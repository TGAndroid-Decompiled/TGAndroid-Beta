package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class pp7 extends x56 implements ww4 {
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
        Object cl1Var;
        fl1 fl1Var;
        tlf tlfVar;
        j4f j4fVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        j4f j4fVar2 = j4f.a;
        switch (b) {
            case 0:
                if (uy5.a((String) obj, ((File) serializable).getName())) {
                    ex8 ex8Var = (ex8) obj2;
                    Object d = ex8Var.d(j4fVar2);
                    if (!(d instanceof dl1)) {
                        j4f j4fVar3 = (j4f) d;
                    } else {
                        Object obj3 = ((el1) zsg.a(new wj1(ex8Var, null, (byte) 2))).a;
                    }
                }
                return j4fVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((la3) serializable).invoke(th2);
                s21 s21Var = (s21) ((fha) obj2).d;
                s21Var.c(th2, false);
                do {
                    s21Var.getClass();
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(s21Var, s21.y);
                    long longVolatile2 = unsafe.getLongVolatile(s21Var, s21.I);
                    if (s21Var.r(longVolatile2, true)) {
                        cl1Var = new cl1(s21Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        dl1 dl1Var = el1.b;
                        if (i < 0) {
                            lv2 lv2Var = u21.k;
                            fl1 fl1Var2 = (fl1) unsafe.getObjectVolatile(s21Var, s21.x);
                            while (true) {
                                if (s21Var.s()) {
                                    cl1Var = new cl1(s21Var.k());
                                } else {
                                    long andIncrement = s21.c.getAndIncrement(s21Var);
                                    long j = u21.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (fl1Var2.d != j2) {
                                        fl1 h = s21Var.h(j2, fl1Var2);
                                        if (h != null) {
                                            fl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        fl1Var = fl1Var2;
                                    }
                                    cl1Var = s21Var.C(fl1Var, i2, andIncrement, lv2Var);
                                    fl1Var2 = fl1Var;
                                    if (cl1Var == u21.m) {
                                        if (lv2Var instanceof tlf) {
                                            tlfVar = (tlf) lv2Var;
                                        } else {
                                            tlfVar = null;
                                        }
                                        if (tlfVar != null) {
                                            tlfVar.a(fl1Var2, i2);
                                        }
                                        s21Var.F(andIncrement);
                                        fl1Var2.i();
                                    } else if (cl1Var == u21.o) {
                                        if (andIncrement < s21Var.o()) {
                                            fl1Var2.b();
                                        }
                                    } else if (cl1Var != u21.n) {
                                        fl1Var2.b();
                                    } else {
                                        vce.b("unexpected");
                                        cl1Var = null;
                                    }
                                }
                            }
                        }
                        cl1Var = dl1Var;
                    }
                    if (cl1Var instanceof dl1) {
                        cl1Var = null;
                    }
                    if (cl1Var != null) {
                        rr2 rr2Var = ((o97) cl1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        rr2Var.P(th);
                        j4fVar = j4fVar2;
                        continue;
                    } else {
                        j4fVar = null;
                        continue;
                    }
                } while (j4fVar != null);
                return j4fVar2;
        }
    }
}
