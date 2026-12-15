package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class tj1 extends zpb implements gw4 {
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
                tj1 tj1Var = new tj1((kq4) obj3, (vj1) obj2, qz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            default:
                tj1 tj1Var2 = new tj1((jb3) obj3, (gw4) obj2, qz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((tj1) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((tj1) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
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
                mjc mjcVar = mjc.a;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                    } else {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    a9f.b(obj);
                    l03 l03Var = (l03) this.c;
                    kq4 kq4Var = (kq4) obj3;
                    vj1 vj1Var = (vj1) obj2;
                    d03 d03Var = vj1Var.a;
                    int i = vj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    g21 g21Var = vj1Var.c;
                    gw4 uj1Var = new uj1(vj1Var, null, (byte) 0);
                    nx8 nx8Var = new nx8(dpe.b(l03Var, d03Var), v6e.a(i, g21Var, 4));
                    nx8Var.R(o03.b, nx8Var, uj1Var);
                    this.b = true;
                    Object a = sxe.a(kq4Var, nx8Var, true, this);
                    if (a != m03Var) {
                        a = mjcVar;
                    }
                    if (a == m03Var) {
                        return m03Var;
                    }
                }
                return mjcVar;
            default:
                jb3 jb3Var = (jb3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    a9f.b(obj);
                    gs2 a2 = u9e.a();
                    p97 p97Var = new p97((gw4) obj2, a2, jb3Var.h.Q(), ((l03) this.c).c());
                    zha zhaVar = jb3Var.l;
                    Object d = ((i21) zhaVar.d).d(p97Var);
                    if (d instanceof zk1) {
                        Throwable th = ((zk1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof al1)) {
                        if (((AtomicInteger) ((akd) zhaVar.e).a).getAndIncrement() == 0) {
                            s5e.b((l03) zhaVar.b, new en4(zhaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == m03Var) {
                            return m03Var;
                        }
                        return h;
                    } else {
                        prb.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
