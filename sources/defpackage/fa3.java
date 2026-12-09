package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class fa3 extends lob implements tv4 {
    public final byte a;
    public Object b;
    public final Object c;

    public fa3(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                fa3 fa3Var = new fa3((t8b) obj2, gz2Var, (byte) 0);
                fa3Var.b = obj;
                return fa3Var;
            case 1:
                fa3 fa3Var2 = new fa3((gs2) obj2, gz2Var, (byte) 1);
                fa3Var2.b = obj;
                return fa3Var2;
            case 2:
                fa3 fa3Var3 = new fa3((fv4) obj2, gz2Var, (byte) 2);
                fa3Var3.b = obj;
                return fa3Var3;
            default:
                fa3 fa3Var4 = new fa3((Set) obj2, gz2Var, (byte) 3);
                fa3Var4.b = obj;
                return fa3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((fa3) create((t8b) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 1:
                ((fa3) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
                return whcVar;
            case 2:
                ((fa3) create((rp7) obj, (gz2) obj2)).invokeSuspend(whcVar);
                return whcVar;
            default:
                return ((fa3) create((rp7) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f7f.b(obj);
                t8b t8bVar = (t8b) this.b;
                if ((t8bVar instanceof t83) && t8bVar.a <= ((t8b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                f7f.b(obj);
                tz2 c = ((b03) this.b).c();
                gs2 gs2Var = (gs2) obj2;
                try {
                    uzb uzbVar = new uzb();
                    uzbVar.f = wze.c(wze.b(c), true, uzbVar);
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = uzb.h;
                        int intVolatile = unsafe.getIntVolatile(uzbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                uzb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(uzbVar, j, intVolatile, 0)) {
                        }
                    }
                    gs2Var.invoke();
                    uzbVar.m();
                    return whcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                f7f.b(obj);
                ((fv4) obj2).invoke((rp7) this.b);
                return whcVar;
            default:
                f7f.b(obj);
                Set<as8> keySet = ((rp7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
                for (as8 as8Var : keySet) {
                    arrayList.add(as8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != vra.a) {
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
