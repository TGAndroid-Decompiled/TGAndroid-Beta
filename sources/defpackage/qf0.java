package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class qf0 extends i86 {
    public static final long n = ez.a.objectFieldOffset(qf0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final xd1 e;
    public yv3 f;
    public final sf0 h;

    public qf0(sf0 sf0Var, xd1 xd1Var) {
        this.h = sf0Var;
        this.e = xd1Var;
    }

    @Override
    public final void l(Throwable th) {
        xd1 xd1Var = this.e;
        if (th != null) {
            a36 E = xd1Var.E(new pu2(th, false), null);
            if (E != null) {
                xd1Var.e(E);
                rf0 rf0Var = (rf0) ez.a.getObjectVolatile(this, n);
                if (rf0Var != null) {
                    rf0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = sf0.b;
        sf0 sf0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(sf0Var) == 0) {
            ek3[] ek3VarArr = sf0Var.a;
            ArrayList arrayList = new ArrayList(ek3VarArr.length);
            for (ek3 ek3Var : ek3VarArr) {
                arrayList.add(ek3Var.getCompleted());
            }
            xd1Var.resumeWith(arrayList);
        }
    }
}
