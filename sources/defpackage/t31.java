package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class t31 implements gve {
    public Object a = w31.p;
    public td1 b;
    public final u31 c;

    public t31(u31 u31Var) {
        this.c = u31Var;
    }

    @Override
    public final void a(jha jhaVar, int i) {
        td1 td1Var = this.b;
        if (td1Var != null) {
            td1Var.a(jhaVar, i);
        }
    }

    public final Object b(q13 q13Var) {
        qm1 qm1Var;
        qm1 qm1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == w31.p || obj == w31.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u31.f;
            u31 u31Var = this.c;
            qm1 qm1Var3 = (qm1) atomicReferenceFieldUpdater.get(u31Var);
            while (true) {
                if (u31Var.s()) {
                    this.a = w31.l;
                    Throwable k = u31Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = p9b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = u31.c.getAndIncrement(u31Var);
                    long j = w31.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (qm1Var3.d != j2) {
                        qm1 h = u31Var.h(j2, qm1Var3);
                        if (h != null) {
                            qm1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        qm1Var = qm1Var3;
                    }
                    Object C = u31Var.C(qm1Var, i2, andIncrement, null);
                    dy2 dy2Var = w31.m;
                    if (C != dy2Var) {
                        dy2 dy2Var2 = w31.o;
                        if (C == dy2Var2) {
                            if (andIncrement < u31Var.o()) {
                                qm1Var.b();
                            }
                            qm1Var3 = qm1Var;
                        } else if (C == w31.n) {
                            td1 a = a3g.a(uxg.a(q13Var));
                            try {
                                this.b = a;
                                Object C2 = u31Var.C(qm1Var, i2, andIncrement, this);
                                if (C2 == dy2Var) {
                                    a(qm1Var, i2);
                                } else {
                                    if (C2 == dy2Var2) {
                                        if (andIncrement < u31Var.o()) {
                                            qm1Var.b();
                                        }
                                        qm1 qm1Var4 = (qm1) u31.f.get(u31Var);
                                        while (true) {
                                            if (u31Var.s()) {
                                                td1 td1Var = this.b;
                                                td1Var.getClass();
                                                this.b = null;
                                                this.a = w31.l;
                                                Throwable k2 = u31Var.k();
                                                if (k2 == null) {
                                                    td1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    td1Var.resumeWith(new ov9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = u31.c.getAndIncrement(u31Var);
                                                long j3 = w31.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (qm1Var4.d != j4) {
                                                    qm1 h2 = u31Var.h(j4, qm1Var4);
                                                    if (h2 != null) {
                                                        qm1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    qm1Var2 = qm1Var4;
                                                }
                                                C2 = u31Var.C(qm1Var2, i3, andIncrement2, this);
                                                jha jhaVar = qm1Var2;
                                                if (C2 == w31.m) {
                                                    a(jhaVar, i3);
                                                    break;
                                                } else if (C2 == w31.o) {
                                                    if (andIncrement2 < u31Var.o()) {
                                                        jhaVar.b();
                                                    }
                                                    qm1Var4 = jhaVar;
                                                } else if (C2 != w31.n) {
                                                    jhaVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        qm1Var.b();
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
                            qm1Var.b();
                            this.a = C;
                        }
                    } else {
                        dld.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
