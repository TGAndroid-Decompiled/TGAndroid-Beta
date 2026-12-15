package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class tj1 extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public tj1(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                tj1 tj1Var = new tj1((lq4) obj3, (vj1) obj2, qz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            default:
                tj1 tj1Var2 = new tj1((jb3) obj3, (hw4) obj2, qz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((tj1) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((tj1) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        m03 m03Var = m03.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                ojc ojcVar = ojc.a;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                    } else {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    c9f.b(obj);
                    l03 l03Var = (l03) this.c;
                    lq4 lq4Var = (lq4) obj3;
                    vj1 vj1Var = (vj1) obj2;
                    d03 d03Var = vj1Var.a;
                    int i = vj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = vj1Var.c;
                    hw4 uj1Var = new uj1(vj1Var, null, (byte) 0);
                    ox8 ox8Var = new ox8(fpe.b(l03Var, d03Var), x6e.a(i, g21Var, 4));
                    ox8Var.R(o03.b, ox8Var, uj1Var);
                    this.b = true;
                    Object a = uxe.a(lq4Var, ox8Var, true, this);
                    if (a != m03Var) {
                        a = ojcVar;
                    }
                    if (a == m03Var) {
                        return m03Var;
                    }
                }
                return ojcVar;
            default:
                jb3 jb3Var = (jb3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    c9f.b(obj);
                    gs2 a2 = w9e.a();
                    q97 q97Var = new q97((hw4) obj2, a2, jb3Var.h.Q(), ((l03) this.c).c());
                    aia aiaVar = jb3Var.l;
                    Object d = ((i21) aiaVar.d).d(q97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((ckd) aiaVar.e).a).getAndIncrement() == 0) {
                            u5e.b((l03) aiaVar.b, new fn4(aiaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == m03Var) {
                            return m03Var;
                        }
                        return h;
                    } else {
                        trb.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
