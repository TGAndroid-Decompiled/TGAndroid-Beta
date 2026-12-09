package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class sj1 extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public sj1(Object obj, Object obj2, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                sj1 sj1Var = new sj1((xp4) obj3, (uj1) obj2, gz2Var, (byte) 0);
                sj1Var.c = obj;
                return sj1Var;
            default:
                sj1 sj1Var2 = new sj1((xa3) obj3, (tv4) obj2, gz2Var, (byte) 1);
                sj1Var2.c = obj;
                return sj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((sj1) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((sj1) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        c03 c03Var = c03.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                whc whcVar = whc.a;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    b03 b03Var = (b03) this.c;
                    xp4 xp4Var = (xp4) obj3;
                    uj1 uj1Var = (uj1) obj2;
                    tz2 tz2Var = uj1Var.a;
                    int i = uj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = uj1Var.c;
                    tv4 tj1Var = new tj1(uj1Var, null, (byte) 0);
                    tw8 tw8Var = new tw8(cne.b(b03Var, tz2Var), a5e.a(i, g21Var, 4));
                    tw8Var.R(e03.b, tw8Var, tj1Var);
                    this.b = true;
                    Object a = uve.a(xp4Var, tw8Var, true, this);
                    if (a != c03Var) {
                        a = whcVar;
                    }
                    if (a == c03Var) {
                        return c03Var;
                    }
                }
                return whcVar;
            default:
                xa3 xa3Var = (xa3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                } else {
                    f7f.b(obj);
                    vr2 a2 = t7e.a();
                    d97 d97Var = new d97((tv4) obj2, a2, xa3Var.h.D(), ((b03) this.c).c());
                    uga ugaVar = xa3Var.l;
                    Object d = ((i21) ugaVar.d).d(d97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((fid) ugaVar.e).b).getAndIncrement() == 0) {
                            x3e.b((b03) ugaVar.b, new om4(ugaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == c03Var) {
                            return c03Var;
                        }
                        return h;
                    } else {
                        bqb.d("Check failed.");
                    }
                }
                return null;
        }
    }
}
