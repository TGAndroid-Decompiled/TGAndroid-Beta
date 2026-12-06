package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class oj1 extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public oj1(Object obj, Object obj2, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                oj1 oj1Var = new oj1((rp4) obj3, (qj1) obj2, bz2Var, (byte) 0);
                oj1Var.c = obj;
                return oj1Var;
            default:
                oj1 oj1Var2 = new oj1((sa3) obj3, (ov4) obj2, bz2Var, (byte) 1);
                oj1Var2.c = obj;
                return oj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((oj1) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((oj1) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        xz2 xz2Var = xz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                chc chcVar = chc.a;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    wz2 wz2Var = (wz2) this.c;
                    rp4 rp4Var = (rp4) obj3;
                    qj1 qj1Var = (qj1) obj2;
                    oz2 oz2Var = qj1Var.a;
                    int i = qj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    b21 b21Var = qj1Var.c;
                    ov4 pj1Var = new pj1(qj1Var, null, (byte) 0);
                    ov8 ov8Var = new ov8(jme.b(wz2Var, oz2Var), h4e.a(i, b21Var, 4));
                    ov8Var.R(zz2.b, ov8Var, pj1Var);
                    this.b = true;
                    Object a = bve.a(rp4Var, ov8Var, true, this);
                    if (a != xz2Var) {
                        a = chcVar;
                    }
                    if (a == xz2Var) {
                        return xz2Var;
                    }
                }
                return chcVar;
            default:
                sa3 sa3Var = (sa3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                } else {
                    i6f.b(obj);
                    qr2 a2 = a7e.a();
                    z77 z77Var = new z77((ov4) obj2, a2, sa3Var.h.G(), ((wz2) this.c).c());
                    z6d z6dVar = sa3Var.l;
                    Object d = ((d21) z6dVar.d).d(z77Var);
                    if (d instanceof uk1) {
                        Throwable th = ((uk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof vk1)) {
                        if (((AtomicInteger) ((mhd) z6dVar.e).a).getAndIncrement() == 0) {
                            e3e.b((wz2) z6dVar.b, new km4(z6dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == xz2Var) {
                            return xz2Var;
                        }
                        return h;
                    } else {
                        fpb.c("Check failed.");
                    }
                }
                return null;
        }
    }
}
