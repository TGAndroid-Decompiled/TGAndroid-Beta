package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ra3 extends dqb implements hw4 {
    public final byte a;
    public Object b;
    public final Object c;

    public ra3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ra3 ra3Var = new ra3((fab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((tv4) obj2, qz2Var, (byte) 2);
                ra3Var3.b = obj;
                return ra3Var3;
            default:
                ra3 ra3Var4 = new ra3((Set) obj2, qz2Var, (byte) 3);
                ra3Var4.b = obj;
                return ra3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((ra3) create((fab) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
                return ojcVar;
            case 2:
                ((ra3) create((eq7) obj, (qz2) obj2)).invokeSuspend(ojcVar);
                return ojcVar;
            default:
                return ((ra3) create((eq7) obj, (qz2) obj2)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c9f.b(obj);
                fab fabVar = (fab) this.b;
                if ((fabVar instanceof f93) && fabVar.a <= ((fab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                c9f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    p1c p1cVar = new p1c();
                    p1cVar.f = u1f.c(u1f.b(c), true, p1cVar);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = p1c.h;
                        int intVolatile = unsafe.getIntVolatile(p1cVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                p1c.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(p1cVar, j, intVolatile, 0)) {
                        }
                    }
                    rs2Var.invoke();
                    p1cVar.m();
                    return ojcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                c9f.b(obj);
                ((tv4) obj2).invoke((eq7) this.b);
                return ojcVar;
            default:
                c9f.b(obj);
                Set<us8> keySet = ((eq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                for (us8 us8Var : keySet) {
                    arrayList.add(us8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != bta.a) {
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
