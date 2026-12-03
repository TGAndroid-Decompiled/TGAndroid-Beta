package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class ij1 extends tlb implements zu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public ij1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ij1 ij1Var = new ij1((fp4) obj3, (kj1) obj2, wy2Var, (byte) 0);
                ij1Var.c = obj;
                return ij1Var;
            default:
                ij1 ij1Var2 = new ij1((na3) obj3, (zu4) obj2, wy2Var, (byte) 1);
                ij1Var2.c = obj;
                return ij1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        sz2 sz2Var = sz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                ffc ffcVar = ffc.a;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    rz2 rz2Var = (rz2) this.c;
                    fp4 fp4Var = (fp4) obj3;
                    kj1 kj1Var = (kj1) obj2;
                    jz2 jz2Var = kj1Var.a;
                    int i = kj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    v11 v11Var = kj1Var.c;
                    zu4 jj1Var = new jj1(kj1Var, null, (byte) 0);
                    au8 au8Var = new au8(oke.b(rz2Var, jz2Var), m2e.a(i, v11Var, 4));
                    au8Var.R(uz2.b, au8Var, jj1Var);
                    this.b = true;
                    Object a = gte.a(fp4Var, au8Var, true, this);
                    if (a != sz2Var) {
                        a = ffcVar;
                    }
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                }
                return ffcVar;
            default:
                na3 na3Var = (na3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    j4f.b(obj);
                    lr2 a2 = f5e.a();
                    h77 h77Var = new h77((zu4) obj2, a2, na3Var.h.s(), ((rz2) this.c).c());
                    c5d c5dVar = na3Var.l;
                    Object d = ((x11) c5dVar.d).d(h77Var);
                    if (d instanceof ok1) {
                        Throwable th = ((ok1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof pk1)) {
                        if (((AtomicInteger) ((rfd) c5dVar.e).a).getAndIncrement() == 0) {
                            j1e.b((rz2) c5dVar.b, new yl4(c5dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == sz2Var) {
                            return sz2Var;
                        }
                        return h;
                    } else {
                        jnb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
