package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class v93 extends tlb implements zu4 {
    public final byte a;
    public Object b;
    public final Object c;

    public v93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                v93 v93Var = new v93((z5b) obj2, wy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93((wr2) obj2, wy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            case 2:
                v93 v93Var3 = new v93((lu4) obj2, wy2Var, (byte) 2);
                v93Var3.b = obj;
                return v93Var3;
            default:
                v93 v93Var4 = new v93((Set) obj2, wy2Var, (byte) 3);
                v93Var4.b = obj;
                return v93Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((v93) create((z5b) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            case 1:
                ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffcVar);
                return ffcVar;
            case 2:
                ((v93) create((sn7) obj, (wy2) obj2)).invokeSuspend(ffcVar);
                return ffcVar;
            default:
                return ((v93) create((sn7) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j4f.b(obj);
                z5b z5bVar = (z5b) this.b;
                if ((z5bVar instanceof j83) && z5bVar.a <= ((z5b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                j4f.b(obj);
                jz2 c = ((rz2) this.b).c();
                wr2 wr2Var = (wr2) obj2;
                try {
                    cxb cxbVar = new cxb();
                    cxbVar.f = cxe.c(cxe.b(c), true, cxbVar);
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = cxb.h;
                        int intVolatile = unsafe.getIntVolatile(cxbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                cxb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 0)) {
                        }
                    }
                    wr2Var.invoke();
                    cxbVar.m();
                    return ffcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                j4f.b(obj);
                ((lu4) obj2).invoke((sn7) this.b);
                return ffcVar;
            default:
                j4f.b(obj);
                Set<ep8> keySet = ((sn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
                for (ep8 ep8Var : keySet) {
                    arrayList.add(ep8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != epa.a) {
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
