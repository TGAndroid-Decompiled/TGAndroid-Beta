package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class ij1 extends ulb implements av4 {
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
                ij1 ij1Var = new ij1((gp4) obj3, (kj1) obj2, wy2Var, (byte) 0);
                ij1Var.c = obj;
                return ij1Var;
            default:
                ij1 ij1Var2 = new ij1((na3) obj3, (av4) obj2, wy2Var, (byte) 1);
                ij1Var2.c = obj;
                return ij1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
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
                gfc gfcVar = gfc.a;
                if (z) {
                    if (z) {
                        k4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k4f.b(obj);
                    rz2 rz2Var = (rz2) this.c;
                    gp4 gp4Var = (gp4) obj3;
                    kj1 kj1Var = (kj1) obj2;
                    jz2 jz2Var = kj1Var.a;
                    int i = kj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    v11 v11Var = kj1Var.c;
                    av4 jj1Var = new jj1(kj1Var, null, (byte) 0);
                    bu8 bu8Var = new bu8(pke.b(rz2Var, jz2Var), n2e.a(i, v11Var, 4));
                    bu8Var.R(uz2.b, bu8Var, jj1Var);
                    this.b = true;
                    Object a = hte.a(gp4Var, bu8Var, true, this);
                    if (a != sz2Var) {
                        a = gfcVar;
                    }
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                }
                return gfcVar;
            default:
                na3 na3Var = (na3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    k4f.b(obj);
                    lr2 a2 = g5e.a();
                    i77 i77Var = new i77((av4) obj2, a2, na3Var.h.s(), ((rz2) this.c).c());
                    d5d d5dVar = na3Var.l;
                    Object d = ((x11) d5dVar.d).d(i77Var);
                    if (d instanceof ok1) {
                        Throwable th = ((ok1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof pk1)) {
                        if (((AtomicInteger) ((sfd) d5dVar.e).a).getAndIncrement() == 0) {
                            k1e.b((rz2) d5dVar.b, new zl4(d5dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == sz2Var) {
                            return sz2Var;
                        }
                        return h;
                    } else {
                        knb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
