package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class e93 extends yib implements kt4 {
    public final byte a;
    public Object b;
    public final Object c;

    public e93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e93 e93Var = new e93((c3b) obj2, fy2Var, (byte) 0);
                e93Var.b = obj;
                return e93Var;
            case 1:
                e93 e93Var2 = new e93((mr2) obj2, fy2Var, (byte) 1);
                e93Var2.b = obj;
                return e93Var2;
            case 2:
                e93 e93Var3 = new e93((ws4) obj2, fy2Var, (byte) 2);
                e93Var3.b = obj;
                return e93Var3;
            default:
                e93 e93Var4 = new e93((Set) obj2, fy2Var, (byte) 3);
                e93Var4.b = obj;
                return e93Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((e93) create((c3b) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                ((e93) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            case 2:
                ((e93) create((wl7) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            default:
                return ((e93) create((wl7) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w0f.b(obj);
                c3b c3bVar = (c3b) this.b;
                if ((c3bVar instanceof s73) && c3bVar.a <= ((c3b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                w0f.b(obj);
                sy2 c = ((az2) this.b).c();
                mr2 mr2Var = (mr2) obj2;
                try {
                    iub iubVar = new iub();
                    iubVar.f = qte.c(qte.b(c), true, iubVar);
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j = iub.h;
                        int intVolatile = unsafe.getIntVolatile(iubVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                iub.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(iubVar, j, intVolatile, 0)) {
                        }
                    }
                    mr2Var.invoke();
                    iubVar.m();
                    return iccVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                w0f.b(obj);
                ((ws4) obj2).invoke((wl7) this.b);
                return iccVar;
            default:
                w0f.b(obj);
                Set<lm8> keySet = ((wl7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(bn2.c(keySet, 10));
                for (lm8 lm8Var : keySet) {
                    arrayList.add(lm8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != kma.a) {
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
