package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ma3 extends lsb implements ow4 {
    public final byte a;
    public Object b;
    public final Object c;

    public ma3(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ma3 ma3Var = new ma3((acb) obj2, nz2Var, (byte) 0);
                ma3Var.b = obj;
                return ma3Var;
            case 1:
                ma3 ma3Var2 = new ma3((ps2) obj2, nz2Var, (byte) 1);
                ma3Var2.b = obj;
                return ma3Var2;
            case 2:
                ma3 ma3Var3 = new ma3((aw4) obj2, nz2Var, (byte) 2);
                ma3Var3.b = obj;
                return ma3Var3;
            default:
                ma3 ma3Var4 = new ma3((Set) obj2, nz2Var, (byte) 3);
                ma3Var4.b = obj;
                return ma3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((ma3) create((acb) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 1:
                ((ma3) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
                return emcVar;
            case 2:
                ((ma3) create((ir7) obj, (nz2) obj2)).invokeSuspend(emcVar);
                return emcVar;
            default:
                return ((ma3) create((ir7) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                icf.b(obj);
                acb acbVar = (acb) this.b;
                if ((acbVar instanceof a93) && acbVar.a <= ((acb) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                icf.b(obj);
                a03 c = ((i03) this.b).c();
                ps2 ps2Var = (ps2) obj2;
                try {
                    b4c b4cVar = new b4c();
                    b4cVar.f = x4f.c(x4f.b(c), true, b4cVar);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b4c.h;
                        int intVolatile = unsafe.getIntVolatile(b4cVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                b4c.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(b4cVar, j, intVolatile, 0)) {
                        }
                    }
                    ps2Var.invoke();
                    b4cVar.m();
                    return emcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                icf.b(obj);
                ((aw4) obj2).invoke((ir7) this.b);
                return emcVar;
            default:
                icf.b(obj);
                Set<mu8> keySet = ((ir7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(eo2.c(keySet, 10));
                for (mu8 mu8Var : keySet) {
                    arrayList.add(mu8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != uua.a) {
                    if (!set.isEmpty()) {
                        for (String str : set) {
                            if (!arrayList.contains(str)) {
                                z = true;
                            }
                        }
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
