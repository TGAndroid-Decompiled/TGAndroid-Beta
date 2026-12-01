package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class vi1 extends xkb implements gu4 {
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
        gec gecVar = gec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
            default:
                return ((vi1) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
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
                gec gecVar = gec.a;
                if (z) {
                    if (z) {
                        i3f.b(obj);
                    } else {
                        nmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i3f.b(obj);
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
                    ht8 ht8Var = new ht8(mje.b(yy2Var, qy2Var), j1e.a(i, j11Var, 4));
                    ht8Var.R(bz2.b, ht8Var, wi1Var);
                    this.b = true;
                    Object a = ese.a(mo4Var, ht8Var, true, this);
                    if (a != zy2Var) {
                        a = gecVar;
                    }
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                }
                return gecVar;
            default:
                u93 u93Var = (u93) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i3f.b(obj);
                        return obj;
                    }
                    nmb.g("call to 'resume' before 'invoke' with coroutine");
                } else {
                    i3f.b(obj);
                    yq2 a2 = d4e.a();
                    o67 o67Var = new o67((gu4) obj2, a2, u93Var.h.v(), ((yy2) this.c).c());
                    a4d a4dVar = u93Var.l;
                    Object d = ((l11) a4dVar.d).d(o67Var);
                    if (d instanceof bk1) {
                        Throwable th = ((bk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof ck1)) {
                        if (((AtomicInteger) ((oed) a4dVar.e).a).getAndIncrement() == 0) {
                            g0e.b((yy2) a4dVar.b, new el4(a4dVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == zy2Var) {
                            return zy2Var;
                        }
                        return h;
                    } else {
                        nmb.g("Check failed.");
                    }
                }
                return null;
        }
    }
}
