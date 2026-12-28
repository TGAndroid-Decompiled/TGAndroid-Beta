package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class r21 implements tlf {
    public Object a = u21.p;
    public lc1 b;
    public final s21 c;

    public r21(s21 s21Var) {
        this.c = s21Var;
    }

    @Override
    public final void a(p7a p7aVar, int i) {
        lc1 lc1Var = this.b;
        if (lc1Var != null) {
            lc1Var.a(p7aVar, i);
        }
    }

    public final Object b(vy2 vy2Var) {
        fl1 fl1Var;
        fl1 fl1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == u21.p || obj == u21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s21.f;
            s21 s21Var = this.c;
            fl1 fl1Var3 = (fl1) atomicReferenceFieldUpdater.get(s21Var);
            while (true) {
                if (s21Var.s()) {
                    this.a = u21.l;
                    Throwable k = s21Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = nya.a;
                        throw k;
                    }
                } else {
                    long andIncrement = s21.c.getAndIncrement(s21Var);
                    long j = u21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (fl1Var3.d != j2) {
                        fl1 h = s21Var.h(j2, fl1Var3);
                        if (h != null) {
                            fl1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        fl1Var = fl1Var3;
                    }
                    Object C = s21Var.C(fl1Var, i2, andIncrement, null);
                    lv2 lv2Var = u21.m;
                    if (C != lv2Var) {
                        lv2 lv2Var2 = u21.o;
                        if (C == lv2Var2) {
                            if (andIncrement < s21Var.o()) {
                                fl1Var.b();
                            }
                            fl1Var3 = fl1Var;
                        } else if (C == u21.n) {
                            lc1 a = ztg.a(dph.a(vy2Var));
                            try {
                                this.b = a;
                                Object C2 = s21Var.C(fl1Var, i2, andIncrement, this);
                                if (C2 == lv2Var) {
                                    a(fl1Var, i2);
                                } else {
                                    if (C2 == lv2Var2) {
                                        if (andIncrement < s21Var.o()) {
                                            fl1Var.b();
                                        }
                                        fl1 fl1Var4 = (fl1) s21.f.get(s21Var);
                                        while (true) {
                                            if (s21Var.s()) {
                                                lc1 lc1Var = this.b;
                                                lc1Var.getClass();
                                                this.b = null;
                                                this.a = u21.l;
                                                Throwable k2 = s21Var.k();
                                                if (k2 == null) {
                                                    lc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    lc1Var.resumeWith(new im9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = s21.c.getAndIncrement(s21Var);
                                                long j3 = u21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (fl1Var4.d != j4) {
                                                    fl1 h2 = s21Var.h(j4, fl1Var4);
                                                    if (h2 != null) {
                                                        fl1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    fl1Var2 = fl1Var4;
                                                }
                                                C2 = s21Var.C(fl1Var2, i3, andIncrement2, this);
                                                p7a p7aVar = fl1Var2;
                                                if (C2 == u21.m) {
                                                    a(p7aVar, i3);
                                                    break;
                                                } else if (C2 == u21.o) {
                                                    if (andIncrement2 < s21Var.o()) {
                                                        p7aVar.b();
                                                    }
                                                    fl1Var4 = p7aVar;
                                                } else if (C2 != u21.n) {
                                                    p7aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        fl1Var.b();
                                    }
                                    this.a = C2;
                                    this.b = null;
                                    a.A(Boolean.TRUE, null);
                                }
                                return a.q();
                            } catch (Throwable th) {
                                a.z();
                                throw th;
                            }
                        } else {
                            fl1Var.b();
                            this.a = C;
                        }
                    } else {
                        vce.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
