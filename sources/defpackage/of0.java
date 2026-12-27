package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class of0 extends d86 {
    public static final long n = cz.a.objectFieldOffset(of0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final td1 e;
    public uv3 f;
    public final qf0 h;

    public of0(qf0 qf0Var, td1 td1Var) {
        this.h = qf0Var;
        this.e = td1Var;
    }

    @Override
    public final void l(Throwable th) {
        td1 td1Var = this.e;
        if (th != null) {
            dy2 E = td1Var.E(new ju2(th, false), null);
            if (E != null) {
                td1Var.e(E);
                pf0 pf0Var = (pf0) cz.a.getObjectVolatile(this, n);
                if (pf0Var != null) {
                    pf0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = qf0.b;
        qf0 qf0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(qf0Var) == 0) {
            xj3[] xj3VarArr = qf0Var.a;
            ArrayList arrayList = new ArrayList(xj3VarArr.length);
            for (xj3 xj3Var : xj3VarArr) {
                arrayList.add(xj3Var.getCompleted());
            }
            td1Var.resumeWith(arrayList);
        }
    }
}
