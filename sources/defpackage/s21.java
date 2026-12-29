package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class s21 implements npf {
    public Object a = v21.p;
    public mc1 b;
    public final t21 c;

    public s21(t21 t21Var) {
        this.c = t21Var;
    }

    @Override
    public final void a(k9a k9aVar, int i) {
        mc1 mc1Var = this.b;
        if (mc1Var != null) {
            mc1Var.a(k9aVar, i);
        }
    }

    public final Object b(xy2 xy2Var) {
        gl1 gl1Var;
        gl1 gl1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == v21.p || obj == v21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t21.f;
            t21 t21Var = this.c;
            gl1 gl1Var3 = (gl1) atomicReferenceFieldUpdater.get(t21Var);
            while (true) {
                if (t21Var.s()) {
                    this.a = v21.l;
                    Throwable k = t21Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = i0b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = t21.c.getAndIncrement(t21Var);
                    long j = v21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (gl1Var3.d != j2) {
                        gl1 h = t21Var.h(j2, gl1Var3);
                        if (h != null) {
                            gl1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        gl1Var = gl1Var3;
                    }
                    Object C = t21Var.C(gl1Var, i2, andIncrement, null);
                    mv2 mv2Var = v21.m;
                    if (C != mv2Var) {
                        mv2 mv2Var2 = v21.o;
                        if (C == mv2Var2) {
                            if (andIncrement < t21Var.o()) {
                                gl1Var.b();
                            }
                            gl1Var3 = gl1Var;
                        } else if (C == v21.n) {
                            mc1 a = pxg.a(ish.a(xy2Var));
                            try {
                                this.b = a;
                                Object C2 = t21Var.C(gl1Var, i2, andIncrement, this);
                                if (C2 == mv2Var) {
                                    a(gl1Var, i2);
                                } else {
                                    if (C2 == mv2Var2) {
                                        if (andIncrement < t21Var.o()) {
                                            gl1Var.b();
                                        }
                                        gl1 gl1Var4 = (gl1) t21.f.get(t21Var);
                                        while (true) {
                                            if (t21Var.s()) {
                                                mc1 mc1Var = this.b;
                                                mc1Var.getClass();
                                                this.b = null;
                                                this.a = v21.l;
                                                Throwable k2 = t21Var.k();
                                                if (k2 == null) {
                                                    mc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    mc1Var.resumeWith(new bo9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = t21.c.getAndIncrement(t21Var);
                                                long j3 = v21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (gl1Var4.d != j4) {
                                                    gl1 h2 = t21Var.h(j4, gl1Var4);
                                                    if (h2 != null) {
                                                        gl1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    gl1Var2 = gl1Var4;
                                                }
                                                C2 = t21Var.C(gl1Var2, i3, andIncrement2, this);
                                                k9a k9aVar = gl1Var2;
                                                if (C2 == v21.m) {
                                                    a(k9aVar, i3);
                                                    break;
                                                } else if (C2 == v21.o) {
                                                    if (andIncrement2 < t21Var.o()) {
                                                        k9aVar.b();
                                                    }
                                                    gl1Var4 = k9aVar;
                                                } else if (C2 != v21.n) {
                                                    k9aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        gl1Var.b();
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
                            gl1Var.b();
                            this.a = C;
                        }
                    } else {
                        rfe.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
