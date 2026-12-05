package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class ij1 extends hnb implements jv4 {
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
                ij1 ij1Var = new ij1((pp4) obj3, (kj1) obj2, wy2Var, (byte) 0);
                ij1Var.c = obj;
                return ij1Var;
            default:
                ij1 ij1Var2 = new ij1((na3) obj3, (jv4) obj2, wy2Var, (byte) 1);
                ij1Var2.c = obj;
                return ij1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((ij1) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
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
                vgc vgcVar = vgc.a;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    rz2 rz2Var = (rz2) this.c;
                    pp4 pp4Var = (pp4) obj3;
                    kj1 kj1Var = (kj1) obj2;
                    jz2 jz2Var = kj1Var.a;
                    int i = kj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    w11 w11Var = kj1Var.c;
                    jv4 jj1Var = new jj1(kj1Var, null, (byte) 0);
                    jv8 jv8Var = new jv8(dme.b(rz2Var, jz2Var), c4e.a(i, w11Var, 4));
                    jv8Var.R(uz2.b, jv8Var, jj1Var);
                    this.b = true;
                    Object a = wue.a(pp4Var, jv8Var, true, this);
                    if (a != sz2Var) {
                        a = vgcVar;
                    }
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                }
                return vgcVar;
            default:
                na3 na3Var = (na3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                } else {
                    e6f.b(obj);
                    mr2 a2 = v6e.a();
                    t77 t77Var = new t77((jv4) obj2, a2, na3Var.h.w(), ((rz2) this.c).c());
                    s6d s6dVar = na3Var.l;
                    Object d = ((y11) s6dVar.d).d(t77Var);
                    if (d instanceof ok1) {
                        Throwable th = ((ok1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof pk1)) {
                        if (((AtomicInteger) ((ghd) s6dVar.e).a).getAndIncrement() == 0) {
                            z2e.b((rz2) s6dVar.b, new im4(s6dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == sz2Var) {
                            return sz2Var;
                        }
                        return h;
                    } else {
                        xob.c("Check failed.");
                    }
                }
                return null;
        }
    }
}
