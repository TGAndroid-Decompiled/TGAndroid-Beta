package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class hj1 extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public hj1(Object obj, Object obj2, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                hj1 hj1Var = new hj1((qn4) obj3, (jj1) obj2, fy2Var, (byte) 0);
                hj1Var.c = obj;
                return hj1Var;
            default:
                hj1 hj1Var2 = new hj1((w93) obj3, (kt4) obj2, fy2Var, (byte) 1);
                hj1Var2.c = obj;
                return hj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((hj1) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((hj1) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        bz2 bz2Var = bz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                icc iccVar = icc.a;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    az2 az2Var = (az2) this.c;
                    qn4 qn4Var = (qn4) obj3;
                    jj1 jj1Var = (jj1) obj2;
                    sy2 sy2Var = jj1Var.a;
                    int i = jj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    x11 x11Var = jj1Var.c;
                    kt4 ij1Var = new ij1(jj1Var, null, (byte) 0);
                    gr8 gr8Var = new gr8(wge.b(az2Var, sy2Var), xyd.a(i, x11Var, 4));
                    gr8Var.R(dz2.b, gr8Var, ij1Var);
                    this.b = true;
                    Object a = gpe.a(qn4Var, gr8Var, true, this);
                    if (a != bz2Var) {
                        a = iccVar;
                    }
                    if (a == bz2Var) {
                        return bz2Var;
                    }
                }
                return iccVar;
            default:
                w93 w93Var = (w93) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    w0f.b(obj);
                    br2 a2 = z0e.a();
                    i57 i57Var = new i57((kt4) obj2, a2, w93Var.h.p(), ((az2) this.c).c());
                    t1d t1dVar = w93Var.l;
                    Object d = ((z11) t1dVar.d).d(i57Var);
                    if (d instanceof nk1) {
                        Throwable th = ((nk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof ok1)) {
                        if (((AtomicInteger) ((jcd) t1dVar.e).b).getAndIncrement() == 0) {
                            vxd.b((az2) t1dVar.b, new kk4(t1dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == bz2Var) {
                            return bz2Var;
                        }
                        return h;
                    } else {
                        okb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
