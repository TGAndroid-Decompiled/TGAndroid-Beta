package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class i83 extends ajb implements vu4 {
    public final byte a;
    public Object b;
    public final Object c;

    public i83(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i83 i83Var = new i83((i3b) obj2, hx2Var, (byte) 0);
                i83Var.b = obj;
                return i83Var;
            case 1:
                i83 i83Var2 = new i83((nq2) obj2, hx2Var, (byte) 1);
                i83Var2.b = obj;
                return i83Var2;
            case 2:
                i83 i83Var3 = new i83((hu4) obj2, hx2Var, (byte) 2);
                i83Var3.b = obj;
                return i83Var3;
            default:
                i83 i83Var4 = new i83((Set) obj2, hx2Var, (byte) 3);
                i83Var4.b = obj;
                return i83Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((i83) create((i3b) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 1:
                ((i83) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
                return fgfVar;
            case 2:
                ((i83) create((in7) obj, (hx2) obj2)).invokeSuspend(fgfVar);
                return fgfVar;
            default:
                return ((i83) create((in7) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                x7i.b(obj);
                i3b i3bVar = (i3b) this.b;
                if ((i3bVar instanceof w63) && i3bVar.a <= ((i3b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                x7i.b(obj);
                ux2 c = ((cy2) this.b).c();
                nq2 nq2Var = (nq2) obj2;
                try {
                    bye byeVar = new bye();
                    byeVar.f = s1i.c(s1i.b(c), true, byeVar);
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long j = bye.h;
                        int intVolatile = unsafe.getIntVolatile(byeVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                bye.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(byeVar, j, intVolatile, 0)) {
                        }
                    }
                    nq2Var.invoke();
                    byeVar.m();
                    return fgfVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                x7i.b(obj);
                ((hu4) obj2).invoke((in7) this.b);
                return fgfVar;
            default:
                x7i.b(obj);
                Set<hp8> keySet = ((in7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(bm2.c(keySet, 10));
                for (hp8 hp8Var : keySet) {
                    arrayList.add(hp8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != dma.a) {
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
