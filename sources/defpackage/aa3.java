package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class aa3 extends pnb implements ov4 {
    public final byte a;
    public Object b;
    public final Object c;

    public aa3(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                aa3 aa3Var = new aa3((x7b) obj2, bz2Var, (byte) 0);
                aa3Var.b = obj;
                return aa3Var;
            case 1:
                aa3 aa3Var2 = new aa3((bs2) obj2, bz2Var, (byte) 1);
                aa3Var2.b = obj;
                return aa3Var2;
            case 2:
                aa3 aa3Var3 = new aa3((av4) obj2, bz2Var, (byte) 2);
                aa3Var3.b = obj;
                return aa3Var3;
            default:
                aa3 aa3Var4 = new aa3((Set) obj2, bz2Var, (byte) 3);
                aa3Var4.b = obj;
                return aa3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((aa3) create((x7b) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 1:
                ((aa3) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
                return chcVar;
            case 2:
                ((aa3) create((ko7) obj, (bz2) obj2)).invokeSuspend(chcVar);
                return chcVar;
            default:
                return ((aa3) create((ko7) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i6f.b(obj);
                x7b x7bVar = (x7b) this.b;
                if ((x7bVar instanceof o83) && x7bVar.a <= ((x7b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                i6f.b(obj);
                oz2 c = ((wz2) this.b).c();
                bs2 bs2Var = (bs2) obj2;
                try {
                    azb azbVar = new azb();
                    azbVar.f = xye.c(xye.b(c), true, azbVar);
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long j = azb.h;
                        int intVolatile = unsafe.getIntVolatile(azbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                azb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(azbVar, j, intVolatile, 0)) {
                        }
                    }
                    bs2Var.invoke();
                    azbVar.m();
                    return chcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                i6f.b(obj);
                ((av4) obj2).invoke((ko7) this.b);
                return chcVar;
            default:
                i6f.b(obj);
                Set<vq8> keySet = ((ko7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
                for (vq8 vq8Var : keySet) {
                    arrayList.add(vq8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != zqa.a) {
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
