package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class vi1 extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public vi1(Object obj, Object obj2, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                vi1 vi1Var = new vi1((mo4) obj3, (xi1) obj2, dy2Var, (byte) 0);
                vi1Var.c = obj;
                return vi1Var;
            default:
                vi1 vi1Var2 = new vi1((u93) obj3, (gu4) obj2, dy2Var, (byte) 1);
                vi1Var2.c = obj;
                return vi1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        zy2 zy2Var = zy2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                lec lecVar = lec.a;
                if (z) {
                    if (z) {
                        m3f.b(obj);
                    } else {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    m3f.b(obj);
                    yy2 yy2Var = (yy2) this.c;
                    mo4 mo4Var = (mo4) obj3;
                    xi1 xi1Var = (xi1) obj2;
                    qy2 qy2Var = xi1Var.a;
                    int i = xi1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    j11 j11Var = xi1Var.c;
                    gu4 wi1Var = new wi1(xi1Var, null, (byte) 0);
                    lt8 lt8Var = new lt8(qje.b(yy2Var, qy2Var), n1e.a(i, j11Var, 4));
                    lt8Var.R(bz2.b, lt8Var, wi1Var);
                    this.b = true;
                    Object a = ise.a(mo4Var, lt8Var, true, this);
                    if (a != zy2Var) {
                        a = lecVar;
                    }
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                }
                return lecVar;
            default:
                u93 u93Var = (u93) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        m3f.b(obj);
                        return obj;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    m3f.b(obj);
                    yq2 a2 = h4e.a();
                    o67 o67Var = new o67((gu4) obj2, a2, u93Var.h.v(), ((yy2) this.c).c());
                    e4d e4dVar = u93Var.l;
                    Object d = ((l11) e4dVar.d).d(o67Var);
                    if (d instanceof bk1) {
                        Throwable th = ((bk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof ck1)) {
                        if (((AtomicInteger) ((sed) e4dVar.e).a).getAndIncrement() == 0) {
                            k0e.b((yy2) e4dVar.b, new el4(e4dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == zy2Var) {
                            return zy2Var;
                        }
                        return h;
                    } else {
                        rmb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
