package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class qe0 extends d76 {
    public static final long n = ey.a.objectFieldOffset(qe0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final ad1 e;
    public tu3 f;
    public final se0 h;

    public qe0(se0 se0Var, ad1 ad1Var) {
        this.h = se0Var;
        this.e = ad1Var;
    }

    @Override
    public final void l(Throwable th) {
        ad1 ad1Var = this.e;
        if (th != null) {
            cv3 E = ad1Var.E(new ot2(th, false), null);
            if (E != null) {
                ad1Var.e(E);
                re0 re0Var = (re0) ey.a.getObjectVolatile(this, n);
                if (re0Var != null) {
                    re0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = se0.b;
        se0 se0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(se0Var) == 0) {
            bj3[] bj3VarArr = se0Var.a;
            ArrayList arrayList = new ArrayList(bj3VarArr.length);
            for (bj3 bj3Var : bj3VarArr) {
                arrayList.add(bj3Var.getCompleted());
            }
            ad1Var.resumeWith(arrayList);
        }
    }
}
