package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class v93 extends ulb implements av4 {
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
                v93 v93Var = new v93((a6b) obj2, wy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93((wr2) obj2, wy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            case 2:
                v93 v93Var3 = new v93((mu4) obj2, wy2Var, (byte) 2);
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
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((v93) create((a6b) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            case 2:
                ((v93) create((tn7) obj, (wy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            default:
                return ((v93) create((tn7) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k4f.b(obj);
                a6b a6bVar = (a6b) this.b;
                if ((a6bVar instanceof j83) && a6bVar.a <= ((a6b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                k4f.b(obj);
                jz2 c = ((rz2) this.b).c();
                wr2 wr2Var = (wr2) obj2;
                try {
                    dxb dxbVar = new dxb();
                    dxbVar.f = dxe.c(dxe.b(c), true, dxbVar);
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = dxb.h;
                        int intVolatile = unsafe.getIntVolatile(dxbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                dxb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(dxbVar, j, intVolatile, 0)) {
                        }
                    }
                    wr2Var.invoke();
                    dxbVar.m();
                    return gfcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                k4f.b(obj);
                ((mu4) obj2).invoke((tn7) this.b);
                return gfcVar;
            default:
                k4f.b(obj);
                Set<fp8> keySet = ((tn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
                for (fp8 fp8Var : keySet) {
                    arrayList.add(fp8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != fpa.a) {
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
