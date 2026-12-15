package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ra3 extends zpb implements gw4 {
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
                ra3 ra3Var = new ra3((eab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((sv4) obj2, qz2Var, (byte) 2);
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
        mjc mjcVar = mjc.a;
        switch (b) {
            case 0:
                return ((ra3) create((eab) obj, (qz2) obj2)).invokeSuspend(mjcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(mjcVar);
                return mjcVar;
            case 2:
                ((ra3) create((dq7) obj, (qz2) obj2)).invokeSuspend(mjcVar);
                return mjcVar;
            default:
                return ((ra3) create((dq7) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a9f.b(obj);
                eab eabVar = (eab) this.b;
                if ((eabVar instanceof f93) && eabVar.a <= ((eab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                a9f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    n1c n1cVar = new n1c();
                    n1cVar.f = s1f.c(s1f.b(c), true, n1cVar);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = n1c.h;
                        int intVolatile = unsafe.getIntVolatile(n1cVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                n1c.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(n1cVar, j, intVolatile, 0)) {
                        }
                    }
                    rs2Var.invoke();
                    n1cVar.m();
                    return mjcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                a9f.b(obj);
                ((sv4) obj2).invoke((dq7) this.b);
                return mjcVar;
            default:
                a9f.b(obj);
                Set<ts8> keySet = ((dq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                for (ts8 ts8Var : keySet) {
                    arrayList.add(ts8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != ata.a) {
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
