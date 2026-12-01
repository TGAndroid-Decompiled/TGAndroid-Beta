package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class vi1 extends alb implements hu4 {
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
                vi1 vi1Var = new vi1((no4) obj3, (xi1) obj2, dy2Var, (byte) 0);
                vi1Var.c = obj;
                return vi1Var;
            default:
                vi1 vi1Var2 = new vi1((u93) obj3, (hu4) obj2, dy2Var, (byte) 1);
                vi1Var2.c = obj;
                return vi1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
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
                jec jecVar = jec.a;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    yy2 yy2Var = (yy2) this.c;
                    no4 no4Var = (no4) obj3;
                    xi1 xi1Var = (xi1) obj2;
                    qy2 qy2Var = xi1Var.a;
                    int i = xi1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    j11 j11Var = xi1Var.c;
                    hu4 wi1Var = new wi1(xi1Var, null, (byte) 0);
                    kt8 kt8Var = new kt8(pje.b(yy2Var, qy2Var), m1e.a(i, j11Var, 4));
                    kt8Var.R(bz2.b, kt8Var, wi1Var);
                    this.b = true;
                    Object a = hse.a(no4Var, kt8Var, true, this);
                    if (a != zy2Var) {
                        a = jecVar;
                    }
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                }
                return jecVar;
            default:
                u93 u93Var = (u93) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    l3f.b(obj);
                    yq2 a2 = g4e.a();
                    p67 p67Var = new p67((hu4) obj2, a2, u93Var.h.v(), ((yy2) this.c).c());
                    d4d d4dVar = u93Var.l;
                    Object d = ((l11) d4dVar.d).d(p67Var);
                    if (d instanceof bk1) {
                        Throwable th = ((bk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof ck1)) {
                        if (((AtomicInteger) ((red) d4dVar.e).a).getAndIncrement() == 0) {
                            j0e.b((yy2) d4dVar.b, new el4(d4dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == zy2Var) {
                            return zy2Var;
                        }
                        return h;
                    } else {
                        qmb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
