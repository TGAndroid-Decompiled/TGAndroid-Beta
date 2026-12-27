package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class tc3 extends b0c implements k15 {
    public final byte a;
    public Object b;
    public final Object c;

    public tc3(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tc3 tc3Var = new tc3((rjb) obj2, p13Var, (byte) 0);
                tc3Var.b = obj;
                return tc3Var;
            case 1:
                tc3 tc3Var2 = new tc3((ru2) obj2, p13Var, (byte) 1);
                tc3Var2.b = obj;
                return tc3Var2;
            case 2:
                tc3 tc3Var3 = new tc3((w05) obj2, p13Var, (byte) 2);
                tc3Var3.b = obj;
                return tc3Var3;
            default:
                tc3 tc3Var4 = new tc3((Set) obj2, p13Var, (byte) 3);
                tc3Var4.b = obj;
                return tc3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((tc3) create((rjb) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 1:
                ((tc3) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
                return rdeVar;
            case 2:
                ((tc3) create((mx7) obj, (p13) obj2)).invokeSuspend(rdeVar);
                return rdeVar;
            default:
                return ((tc3) create((mx7) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q5h.b(obj);
                rjb rjbVar = (rjb) this.b;
                if ((rjbVar instanceof hb3) && rjbVar.a <= ((rjb) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                q5h.b(obj);
                c23 c = ((k23) this.b).c();
                ru2 ru2Var = (ru2) obj2;
                try {
                    cvd cvdVar = new cvd();
                    cvdVar.f = xyg.c(xyg.b(c), true, cvdVar);
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = cvd.h;
                        int intVolatile = unsafe.getIntVolatile(cvdVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                cvd.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(cvdVar, j, intVolatile, 0)) {
                        }
                    }
                    ru2Var.invoke();
                    cvdVar.m();
                    return rdeVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                q5h.b(obj);
                ((w05) obj2).invoke((mx7) this.b);
                return rdeVar;
            default:
                q5h.b(obj);
                Set<x09> keySet = ((mx7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(dq2.c(keySet, 10));
                for (x09 x09Var : keySet) {
                    arrayList.add(x09Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != c2b.a) {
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
