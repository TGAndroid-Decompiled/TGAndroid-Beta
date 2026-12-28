package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class vj1 extends dob implements kx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public vj1(Object obj, Object obj2, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                vj1 vj1Var = new vj1((fr4) obj3, (xj1) obj2, uy2Var, (byte) 0);
                vj1Var.c = obj;
                return vj1Var;
            default:
                vj1 vj1Var2 = new vj1((oa3) obj3, (kx4) obj2, uy2Var, (byte) 1);
                vj1Var2.c = obj;
                return vj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((vj1) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((vj1) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        qz2 qz2Var = qz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                j4f j4fVar = j4f.a;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                    } else {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    gwh.b(obj);
                    pz2 pz2Var = (pz2) this.c;
                    fr4 fr4Var = (fr4) obj3;
                    xj1 xj1Var = (xj1) obj2;
                    hz2 hz2Var = xj1Var.a;
                    int i = xj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    q21 q21Var = xj1Var.c;
                    kx4 wj1Var = new wj1(xj1Var, null, (byte) 0);
                    ex8 ex8Var = new ex8(xdh.b(pz2Var, hz2Var), vvg.a(i, q21Var, 4));
                    ex8Var.R(sz2.b, ex8Var, wj1Var);
                    this.b = true;
                    Object a = ilh.a(fr4Var, ex8Var, true, this);
                    if (a != qz2Var) {
                        a = j4fVar;
                    }
                    if (a == qz2Var) {
                        return qz2Var;
                    }
                }
                return j4fVar;
            default:
                oa3 oa3Var = (oa3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    gwh.b(obj);
                    rr2 a2 = mch.a();
                    o97 o97Var = new o97((kx4) obj2, a2, oa3Var.h.j(), ((pz2) this.c).c());
                    fha fhaVar = oa3Var.l;
                    Object d = ((s21) fhaVar.d).d(o97Var);
                    if (d instanceof cl1) {
                        Throwable th = ((cl1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof dl1)) {
                        if (((AtomicInteger) ((yu9) fhaVar.e).b).getAndIncrement() == 0) {
                            atg.b((pz2) fhaVar.b, new zn4(fhaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == qz2Var) {
                            return qz2Var;
                        }
                        return h;
                    } else {
                        vce.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
