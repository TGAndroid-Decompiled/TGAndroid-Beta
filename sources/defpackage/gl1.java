package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class gl1 extends b0c implements k15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public gl1(Object obj, Object obj2, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gl1 gl1Var = new gl1((dv4) obj3, (il1) obj2, p13Var, (byte) 0);
                gl1Var.c = obj;
                return gl1Var;
            default:
                gl1 gl1Var2 = new gl1((ld3) obj3, (k15) obj2, p13Var, (byte) 1);
                gl1Var2.c = obj;
                return gl1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((gl1) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((gl1) create(k23Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        l23 l23Var = l23.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                rde rdeVar = rde.a;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                    } else {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q5h.b(obj);
                    k23 k23Var = (k23) this.c;
                    dv4 dv4Var = (dv4) obj3;
                    il1 il1Var = (il1) obj2;
                    c23 c23Var = il1Var.a;
                    int i = il1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    s31 s31Var = il1Var.c;
                    k15 hl1Var = new hl1(il1Var, null, (byte) 0);
                    s59 s59Var = new s59(lmg.b(k23Var, c23Var), s3g.a(i, s31Var, 4));
                    s59Var.R(n23.b, s59Var, hl1Var);
                    this.b = true;
                    Object a = qug.a(dv4Var, s59Var, true, this);
                    if (a != l23Var) {
                        a = rdeVar;
                    }
                    if (a == l23Var) {
                        return l23Var;
                    }
                }
                return rdeVar;
            default:
                ld3 ld3Var = (ld3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    q5h.b(obj);
                    gu2 a2 = blg.a();
                    mg7 mg7Var = new mg7((k15) obj2, a2, ld3Var.h.h(), ((k23) this.c).c());
                    ira iraVar = ld3Var.l;
                    Object d = ((u31) iraVar.d).d(mg7Var);
                    if (d instanceof nm1) {
                        Throwable th = ((nm1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof om1)) {
                        if (((AtomicInteger) ((mgf) iraVar.e).b).getAndIncrement() == 0) {
                            i2g.b((k23) iraVar.b, new ur4(iraVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == l23Var) {
                            return l23Var;
                        }
                        return h;
                    } else {
                        dld.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
