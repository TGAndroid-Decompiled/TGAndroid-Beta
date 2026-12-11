package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class da3 extends hob implements rv4 {
    public final byte a;
    public Object b;
    public final Object c;

    public da3(Object obj, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                da3 da3Var = new da3((o8b) obj2, dz2Var, (byte) 0);
                da3Var.b = obj;
                return da3Var;
            case 1:
                da3 da3Var2 = new da3((fs2) obj2, dz2Var, (byte) 1);
                da3Var2.b = obj;
                return da3Var2;
            case 2:
                da3 da3Var3 = new da3((dv4) obj2, dz2Var, (byte) 2);
                da3Var3.b = obj;
                return da3Var3;
            default:
                da3 da3Var4 = new da3((Set) obj2, dz2Var, (byte) 3);
                da3Var4.b = obj;
                return da3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((da3) create((o8b) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 1:
                ((da3) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhcVar);
                return mhcVar;
            case 2:
                ((da3) create((ep7) obj, (dz2) obj2)).invokeSuspend(mhcVar);
                return mhcVar;
            default:
                return ((da3) create((ep7) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w6f.b(obj);
                o8b o8bVar = (o8b) this.b;
                if ((o8bVar instanceof r83) && o8bVar.a <= ((o8b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                w6f.b(obj);
                qz2 c = ((yz2) this.b).c();
                fs2 fs2Var = (fs2) obj2;
                try {
                    pzb pzbVar = new pzb();
                    pzbVar.f = nze.c(nze.b(c), true, pzbVar);
                    while (true) {
                        Unsafe unsafe = ay.a;
                        long j = pzb.h;
                        int intVolatile = unsafe.getIntVolatile(pzbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                pzb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(pzbVar, j, intVolatile, 0)) {
                        }
                    }
                    fs2Var.invoke();
                    pzbVar.m();
                    return mhcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                w6f.b(obj);
                ((dv4) obj2).invoke((ep7) this.b);
                return mhcVar;
            default:
                w6f.b(obj);
                Set<qr8> keySet = ((ep7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
                for (qr8 qr8Var : keySet) {
                    arrayList.add(qr8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != ora.a) {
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
