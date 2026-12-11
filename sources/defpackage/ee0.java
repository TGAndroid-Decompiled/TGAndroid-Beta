package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ee0 extends x06 {
    public static final long n = ay.a.objectFieldOffset(ee0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final gc1 e;
    public nr3 f;
    public final ge0 h;

    public ee0(ge0 ge0Var, gc1 gc1Var) {
        this.h = ge0Var;
        this.e = gc1Var;
    }

    @Override
    public final void l(Throwable th) {
        gc1 gc1Var = this.e;
        if (th != null) {
            qv2 E = gc1Var.E(new xr2(th, false), null);
            if (E != null) {
                gc1Var.e(E);
                fe0 fe0Var = (fe0) ay.a.getObjectVolatile(this, n);
                if (fe0Var != null) {
                    fe0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ge0.b;
        ge0 ge0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(ge0Var) == 0) {
            ag3[] ag3VarArr = ge0Var.a;
            ArrayList arrayList = new ArrayList(ag3VarArr.length);
            for (ag3 ag3Var : ag3VarArr) {
                arrayList.add(ag3Var.getCompleted());
            }
            gc1Var.resumeWith(arrayList);
        }
    }
}
