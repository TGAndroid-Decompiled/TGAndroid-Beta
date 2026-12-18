package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class nk1 extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public nk1(Object obj, Object obj2, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                nk1 nk1Var = new nk1((eu4) obj3, (pk1) obj2, v03Var, (byte) 0);
                nk1Var.c = obj;
                return nk1Var;
            default:
                nk1 nk1Var2 = new nk1((pc3) obj3, (l05) obj2, v03Var, (byte) 1);
                nk1Var2.c = obj;
                return nk1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((nk1) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((nk1) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        r13 r13Var = r13.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                fsc fscVar = fsc.a;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                    } else {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wjf.b(obj);
                    q13 q13Var = (q13) this.c;
                    eu4 eu4Var = (eu4) obj3;
                    pk1 pk1Var = (pk1) obj2;
                    i13 i13Var = pk1Var.a;
                    int i = pk1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    y21 y21Var = pk1Var.c;
                    l05 ok1Var = new ok1(pk1Var, null, (byte) 0);
                    i49 i49Var = new i49(l0f.b(q13Var, i13Var), rhe.a(i, y21Var, 4));
                    i49Var.R(t13.b, i49Var, ok1Var);
                    this.b = true;
                    Object a = u8f.a(eu4Var, i49Var, true, this);
                    if (a != r13Var) {
                        a = fscVar;
                    }
                    if (a == r13Var) {
                        return r13Var;
                    }
                }
                return fscVar;
            default:
                pc3 pc3Var = (pc3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wjf.b(obj);
                    lt2 a2 = cze.a();
                    if7 if7Var = new if7((l05) obj2, a2, pc3Var.h.a0(), ((q13) this.c).c());
                    zjd zjdVar = pc3Var.l;
                    Object d = ((a31) zjdVar.d).d(if7Var);
                    if (d instanceof vl1) {
                        Throwable th = ((vl1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof wl1)) {
                        if (((AtomicInteger) ((sud) zjdVar.e).b).getAndIncrement() == 0) {
                            lge.b((q13) zjdVar.b, new wq4(zjdVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == r13Var) {
                            return r13Var;
                        }
                        return h;
                    } else {
                        wzb.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
