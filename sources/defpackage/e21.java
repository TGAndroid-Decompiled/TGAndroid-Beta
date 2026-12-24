package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class e21 implements l2d {
    public Object a = h21.p;
    public gc1 b;
    public final f21 c;

    public e21(f21 f21Var) {
        this.c = f21Var;
    }

    @Override
    public final void a(daa daaVar, int i) {
        gc1 gc1Var = this.b;
        if (gc1Var != null) {
            gc1Var.a(daaVar, i);
        }
    }

    public final Object b(lq4 lq4Var) {
        zk1 zk1Var;
        zk1 zk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == h21.p || obj == h21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f21.f;
            f21 f21Var = this.c;
            zk1 zk1Var3 = (zk1) atomicReferenceFieldUpdater.get(f21Var);
            while (true) {
                if (f21Var.s()) {
                    this.a = h21.l;
                    Throwable k = f21Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = b2b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = f21.c.getAndIncrement(f21Var);
                    long j = h21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (zk1Var3.d != j2) {
                        zk1 h = f21Var.h(j2, zk1Var3);
                        if (h != null) {
                            zk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        zk1Var = zk1Var3;
                    }
                    Object C = f21Var.C(zk1Var, i2, andIncrement, null);
                    kf3 kf3Var = h21.m;
                    if (C != kf3Var) {
                        kf3 kf3Var2 = h21.o;
                        if (C == kf3Var2) {
                            if (andIncrement < f21Var.o()) {
                                zk1Var.b();
                            }
                            zk1Var3 = zk1Var;
                        } else if (C == h21.n) {
                            gc1 a = o9e.a(l4f.a(lq4Var));
                            try {
                                this.b = a;
                                Object C2 = f21Var.C(zk1Var, i2, andIncrement, this);
                                if (C2 == kf3Var) {
                                    a(zk1Var, i2);
                                } else {
                                    if (C2 == kf3Var2) {
                                        if (andIncrement < f21Var.o()) {
                                            zk1Var.b();
                                        }
                                        zk1 zk1Var4 = (zk1) f21.f.get(f21Var);
                                        while (true) {
                                            if (f21Var.s()) {
                                                gc1 gc1Var = this.b;
                                                gc1Var.getClass();
                                                this.b = null;
                                                this.a = h21.l;
                                                Throwable k2 = f21Var.k();
                                                if (k2 == null) {
                                                    gc1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    gc1Var.resumeWith(new ap9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = f21.c.getAndIncrement(f21Var);
                                                long j3 = h21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (zk1Var4.d != j4) {
                                                    zk1 h2 = f21Var.h(j4, zk1Var4);
                                                    if (h2 != null) {
                                                        zk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    zk1Var2 = zk1Var4;
                                                }
                                                C2 = f21Var.C(zk1Var2, i3, andIncrement2, this);
                                                daa daaVar = zk1Var2;
                                                if (C2 == h21.m) {
                                                    a(daaVar, i3);
                                                    break;
                                                } else if (C2 == h21.o) {
                                                    if (andIncrement2 < f21Var.o()) {
                                                        daaVar.b();
                                                    }
                                                    zk1Var4 = daaVar;
                                                } else if (C2 != h21.n) {
                                                    daaVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        zk1Var.b();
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
                            zk1Var.b();
                            this.a = C;
                        }
                    } else {
                        cub.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
