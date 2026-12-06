package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class c21 implements nwc {
    public Object a = f21.p;
    public bc1 b;
    public final d21 c;

    public c21(d21 d21Var) {
        this.c = d21Var;
    }

    @Override
    public final void a(k6a k6aVar, int i) {
        bc1 bc1Var = this.b;
        if (bc1Var != null) {
            bc1Var.a(k6aVar, i);
        }
    }

    public final Object b(sp4 sp4Var) {
        xk1 xk1Var;
        xk1 xk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == f21.p || obj == f21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d21.f;
            d21 d21Var = this.c;
            xk1 xk1Var3 = (xk1) atomicReferenceFieldUpdater.get(d21Var);
            while (true) {
                if (d21Var.s()) {
                    this.a = f21.l;
                    Throwable k = d21Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = zxa.a;
                        throw k;
                    }
                } else {
                    long andIncrement = d21.c.getAndIncrement(d21Var);
                    long j = f21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (xk1Var3.d != j2) {
                        xk1 h = d21Var.h(j2, xk1Var3);
                        if (h != null) {
                            xk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        xk1Var = xk1Var3;
                    }
                    Object C = d21Var.C(xk1Var, i2, andIncrement, null);
                    xu5 xu5Var = f21.m;
                    if (C != xu5Var) {
                        xu5 xu5Var2 = f21.o;
                        if (C == xu5Var2) {
                            if (andIncrement < d21Var.o()) {
                                xk1Var.b();
                            }
                            xk1Var3 = xk1Var;
                        } else if (C == f21.n) {
                            bc1 a = v3e.a(lye.a(sp4Var));
                            try {
                                this.b = a;
                                Object C2 = d21Var.C(xk1Var, i2, andIncrement, this);
                                if (C2 == xu5Var) {
                                    a(xk1Var, i2);
                                } else {
                                    if (C2 == xu5Var2) {
                                        if (andIncrement < d21Var.o()) {
                                            xk1Var.b();
                                        }
                                        xk1 xk1Var4 = (xk1) d21.f.get(d21Var);
                                        while (true) {
                                            if (d21Var.s()) {
                                                bc1 bc1Var = this.b;
                                                bc1Var.getClass();
                                                this.b = null;
                                                this.a = f21.l;
                                                Throwable k2 = d21Var.k();
                                                if (k2 == null) {
                                                    bc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    bc1Var.resumeWith(new il9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = d21.c.getAndIncrement(d21Var);
                                                long j3 = f21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (xk1Var4.d != j4) {
                                                    xk1 h2 = d21Var.h(j4, xk1Var4);
                                                    if (h2 != null) {
                                                        xk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    xk1Var2 = xk1Var4;
                                                }
                                                C2 = d21Var.C(xk1Var2, i3, andIncrement2, this);
                                                k6a k6aVar = xk1Var2;
                                                if (C2 == f21.m) {
                                                    a(k6aVar, i3);
                                                    break;
                                                } else if (C2 == f21.o) {
                                                    if (andIncrement2 < d21Var.o()) {
                                                        k6aVar.b();
                                                    }
                                                    xk1Var4 = k6aVar;
                                                } else if (C2 != f21.n) {
                                                    k6aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        xk1Var.b();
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
                            xk1Var.b();
                            this.a = C;
                        }
                    } else {
                        fpb.c("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
