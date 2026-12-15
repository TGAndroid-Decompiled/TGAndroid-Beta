package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ra3 extends fqb implements jw4 {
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
                ra3 ra3Var = new ra3((hab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((vv4) obj2, qz2Var, (byte) 2);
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
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                return ((ra3) create((hab) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(qjcVar);
                return qjcVar;
            case 2:
                ((ra3) create((gq7) obj, (qz2) obj2)).invokeSuspend(qjcVar);
                return qjcVar;
            default:
                return ((ra3) create((gq7) obj, (qz2) obj2)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e9f.b(obj);
                hab habVar = (hab) this.b;
                if ((habVar instanceof f93) && habVar.a <= ((hab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                e9f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    r1c r1cVar = new r1c();
                    r1cVar.f = w1f.c(w1f.b(c), true, r1cVar);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = r1c.h;
                        int intVolatile = unsafe.getIntVolatile(r1cVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                r1c.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(r1cVar, j, intVolatile, 0)) {
                        }
                    }
                    rs2Var.invoke();
                    r1cVar.m();
                    return qjcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                e9f.b(obj);
                ((vv4) obj2).invoke((gq7) this.b);
                return qjcVar;
            default:
                e9f.b(obj);
                Set<ws8> keySet = ((gq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                for (ws8 ws8Var : keySet) {
                    arrayList.add(ws8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != dta.a) {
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
