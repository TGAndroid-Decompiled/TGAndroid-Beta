package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class f83 extends oib implements ft4 {
    public final byte a;
    public Object b;
    public final Object c;

    public f83(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f83 f83Var = new f83((w2b) obj2, ix2Var, (byte) 0);
                f83Var.b = obj;
                return f83Var;
            case 1:
                f83 f83Var2 = new f83((pq2) obj2, ix2Var, (byte) 1);
                f83Var2.b = obj;
                return f83Var2;
            case 2:
                f83 f83Var3 = new f83((rs4) obj2, ix2Var, (byte) 2);
                f83Var3.b = obj;
                return f83Var3;
            default:
                f83 f83Var4 = new f83((Set) obj2, ix2Var, (byte) 3);
                f83Var4.b = obj;
                return f83Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((f83) create((w2b) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 1:
                ((f83) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            case 2:
                ((f83) create((bl7) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            default:
                return ((f83) create((bl7) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k0f.b(obj);
                w2b w2bVar = (w2b) this.b;
                if ((w2bVar instanceof t63) && w2bVar.a <= ((w2b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                k0f.b(obj);
                vx2 c = ((dy2) this.b).c();
                pq2 pq2Var = (pq2) obj2;
                try {
                    vtb vtbVar = new vtb();
                    vtbVar.f = dte.c(dte.b(c), true, vtbVar);
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = vtb.h;
                        int intVolatile = unsafe.getIntVolatile(vtbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                vtb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(vtbVar, j, intVolatile, 0)) {
                        }
                    }
                    pq2Var.invoke();
                    vtbVar.m();
                    return xbcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                k0f.b(obj);
                ((rs4) obj2).invoke((bl7) this.b);
                return xbcVar;
            default:
                k0f.b(obj);
                Set<bm8> keySet = ((bl7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(dm2.c(keySet, 10));
                for (bm8 bm8Var : keySet) {
                    arrayList.add(bm8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != cma.a) {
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
