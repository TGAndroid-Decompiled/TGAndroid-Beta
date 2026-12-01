package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class c93 extends xkb implements gu4 {
    public final byte a;
    public Object b;
    public final Object c;

    public c93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c93 c93Var = new c93((d5b) obj2, dy2Var, (byte) 0);
                c93Var.b = obj;
                return c93Var;
            case 1:
                c93 c93Var2 = new c93((jr2) obj2, dy2Var, (byte) 1);
                c93Var2.b = obj;
                return c93Var2;
            case 2:
                c93 c93Var3 = new c93((st4) obj2, dy2Var, (byte) 2);
                c93Var3.b = obj;
                return c93Var3;
            default:
                c93 c93Var4 = new c93((Set) obj2, dy2Var, (byte) 3);
                c93Var4.b = obj;
                return c93Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        switch (b) {
            case 0:
                return ((c93) create((d5b) obj, (dy2) obj2)).invokeSuspend(gecVar);
            case 1:
                ((c93) create((yy2) obj, (dy2) obj2)).invokeSuspend(gecVar);
                return gecVar;
            case 2:
                ((c93) create((cn7) obj, (dy2) obj2)).invokeSuspend(gecVar);
                return gecVar;
            default:
                return ((c93) create((cn7) obj, (dy2) obj2)).invokeSuspend(gecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gec gecVar = gec.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i3f.b(obj);
                d5b d5bVar = (d5b) this.b;
                if ((d5bVar instanceof q73) && d5bVar.a <= ((d5b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                i3f.b(obj);
                qy2 c = ((yy2) this.b).c();
                jr2 jr2Var = (jr2) obj2;
                try {
                    fwb fwbVar = new fwb();
                    fwbVar.f = bwe.c(bwe.b(c), true, fwbVar);
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = fwb.h;
                        int intVolatile = unsafe.getIntVolatile(fwbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                fwb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(fwbVar, j, intVolatile, 0)) {
                        }
                    }
                    jr2Var.invoke();
                    fwbVar.m();
                    return gecVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                i3f.b(obj);
                ((st4) obj2).invoke((cn7) this.b);
                return gecVar;
            default:
                i3f.b(obj);
                Set<mo8> keySet = ((cn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
                for (mo8 mo8Var : keySet) {
                    arrayList.add(mo8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != moa.a) {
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
