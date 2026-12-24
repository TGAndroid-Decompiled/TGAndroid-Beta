package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class qf0 extends l86 {
    public static final long n = ez.a.objectFieldOffset(qf0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final zd1 e;
    public aw3 f;
    public final sf0 h;

    public qf0(sf0 sf0Var, zd1 zd1Var) {
        this.h = sf0Var;
        this.e = zd1Var;
    }

    @Override
    public final void l(Throwable th) {
        zd1 zd1Var = this.e;
        if (th != null) {
            e36 E = zd1Var.E(new ru2(th, false), null);
            if (E != null) {
                zd1Var.e(E);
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
            gk3[] gk3VarArr = sf0Var.a;
            ArrayList arrayList = new ArrayList(gk3VarArr.length);
            for (gk3 gk3Var : gk3VarArr) {
                arrayList.add(gk3Var.getCompleted());
            }
            zd1Var.resumeWith(arrayList);
        }
    }
}
