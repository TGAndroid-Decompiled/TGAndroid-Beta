package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class h21 implements czc {
    public Object a = k21.p;
    public jc1 b;
    public final i21 c;

    public h21(i21 i21Var) {
        this.c = i21Var;
    }

    @Override
    public final void a(g8a g8aVar, int i) {
        jc1 jc1Var = this.b;
        if (jc1Var != null) {
            jc1Var.a(g8aVar, i);
        }
    }

    public final Object b(mq4 mq4Var) {
        cl1 cl1Var;
        cl1 cl1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == k21.p || obj == k21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i21.f;
            i21 i21Var = this.c;
            cl1 cl1Var3 = (cl1) atomicReferenceFieldUpdater.get(i21Var);
            while (true) {
                if (i21Var.s()) {
                    this.a = k21.l;
                    Throwable k = i21Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = d0b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = i21.c.getAndIncrement(i21Var);
                    long j = k21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (cl1Var3.d != j2) {
                        cl1 h = i21Var.h(j2, cl1Var3);
                        if (h != null) {
                            cl1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        cl1Var = cl1Var3;
                    }
                    Object C = i21Var.C(cl1Var, i2, andIncrement, null);
                    zk9 zk9Var = k21.m;
                    if (C != zk9Var) {
                        zk9 zk9Var2 = k21.o;
                        if (C == zk9Var2) {
                            if (andIncrement < i21Var.o()) {
                                cl1Var.b();
                            }
                            cl1Var3 = cl1Var;
                        } else if (C == k21.n) {
                            jc1 a = l6e.a(f1f.a(mq4Var));
                            try {
                                this.b = a;
                                Object C2 = i21Var.C(cl1Var, i2, andIncrement, this);
                                if (C2 == zk9Var) {
                                    a(cl1Var, i2);
                                } else {
                                    if (C2 == zk9Var2) {
                                        if (andIncrement < i21Var.o()) {
                                            cl1Var.b();
                                        }
                                        cl1 cl1Var4 = (cl1) i21.f.get(i21Var);
                                        while (true) {
                                            if (i21Var.s()) {
                                                jc1 jc1Var = this.b;
                                                jc1Var.getClass();
                                                this.b = null;
                                                this.a = k21.l;
                                                Throwable k2 = i21Var.k();
                                                if (k2 == null) {
                                                    jc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    jc1Var.resumeWith(new bn9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = i21.c.getAndIncrement(i21Var);
                                                long j3 = k21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (cl1Var4.d != j4) {
                                                    cl1 h2 = i21Var.h(j4, cl1Var4);
                                                    if (h2 != null) {
                                                        cl1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    cl1Var2 = cl1Var4;
                                                }
                                                C2 = i21Var.C(cl1Var2, i3, andIncrement2, this);
                                                g8a g8aVar = cl1Var2;
                                                if (C2 == k21.m) {
                                                    a(g8aVar, i3);
                                                    break;
                                                } else if (C2 == k21.o) {
                                                    if (andIncrement2 < i21Var.o()) {
                                                        g8aVar.b();
                                                    }
                                                    cl1Var4 = g8aVar;
                                                } else if (C2 != k21.n) {
                                                    g8aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        cl1Var.b();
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
                            cl1Var.b();
                            this.a = C;
                        }
                    } else {
                        trb.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
