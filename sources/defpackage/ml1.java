package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class ml1 extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public ml1(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ml1 ml1Var = new ml1((jv4) obj3, (ol1) obj2, x13Var, (byte) 0);
                ml1Var.c = obj;
                return ml1Var;
            default:
                ml1 ml1Var2 = new ml1((td3) obj3, (q15) obj2, x13Var, (byte) 1);
                ml1Var2.c = obj;
                return ml1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((ml1) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((ml1) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        t23 t23Var = t23.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                nuc nucVar = nuc.a;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                    } else {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jmf.b(obj);
                    s23 s23Var = (s23) this.c;
                    jv4 jv4Var = (jv4) obj3;
                    ol1 ol1Var = (ol1) obj2;
                    k23 k23Var = ol1Var.a;
                    int i = ol1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    y31 y31Var = ol1Var.c;
                    q15 nl1Var = new nl1(ol1Var, null, (byte) 0);
                    x59 x59Var = new x59(z2f.b(s23Var, k23Var), hke.a(i, y31Var, 4));
                    x59Var.R(v23.b, x59Var, nl1Var);
                    this.b = true;
                    Object a = hbf.a(jv4Var, x59Var, true, this);
                    if (a != t23Var) {
                        a = nucVar;
                    }
                    if (a == t23Var) {
                        return t23Var;
                    }
                }
                return nucVar;
            default:
                td3 td3Var = (td3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                } else {
                    jmf.b(obj);
                    ou2 a2 = q1f.a();
                    vg7 vg7Var = new vg7((q15) obj2, a2, td3Var.h.a0(), ((s23) this.c).c());
                    omd omdVar = td3Var.l;
                    Object d = ((a41) omdVar.d).d(vg7Var);
                    if (d instanceof tm1) {
                        Throwable th = ((tm1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof um1)) {
                        if (((AtomicInteger) ((fxd) omdVar.e).b).getAndIncrement() == 0) {
                            bje.b((s23) omdVar.b, new ds4(omdVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == t23Var) {
                            return t23Var;
                        }
                        return h;
                    } else {
                        w5c.h("Check failed.");
                    }
                }
                return null;
        }
    }
}
