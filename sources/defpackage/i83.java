package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class i83 extends vjb implements kt4 {
    public final byte a;
    public Object b;
    public final Object c;

    public i83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i83 i83Var = new i83((c4b) obj2, kx2Var, (byte) 0);
                i83Var.b = obj;
                return i83Var;
            case 1:
                i83 i83Var2 = new i83((qq2) obj2, kx2Var, (byte) 1);
                i83Var2.b = obj;
                return i83Var2;
            case 2:
                i83 i83Var3 = new i83((ws4) obj2, kx2Var, (byte) 2);
                i83Var3.b = obj;
                return i83Var3;
            default:
                i83 i83Var4 = new i83((Set) obj2, kx2Var, (byte) 3);
                i83Var4.b = obj;
                return i83Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((i83) create((c4b) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 1:
                ((i83) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
                return edcVar;
            case 2:
                ((i83) create((dm7) obj, (kx2) obj2)).invokeSuspend(edcVar);
                return edcVar;
            default:
                return ((i83) create((dm7) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e2f.b(obj);
                c4b c4bVar = (c4b) this.b;
                if ((c4bVar instanceof w63) && c4bVar.a <= ((c4b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                e2f.b(obj);
                xx2 c = ((fy2) this.b).c();
                qq2 qq2Var = (qq2) obj2;
                try {
                    dvb dvbVar = new dvb();
                    dvbVar.f = yue.c(yue.b(c), true, dvbVar);
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = dvb.h;
                        int intVolatile = unsafe.getIntVolatile(dvbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                dvb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(dvbVar, j, intVolatile, 0)) {
                        }
                    }
                    qq2Var.invoke();
                    dvbVar.m();
                    return edcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                e2f.b(obj);
                ((ws4) obj2).invoke((dm7) this.b);
                return edcVar;
            default:
                e2f.b(obj);
                Set<kn8> keySet = ((dm7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(em2.c(keySet, 10));
                for (kn8 kn8Var : keySet) {
                    arrayList.add(kn8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != jna.a) {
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
