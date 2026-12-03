package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ud0 extends gz5 {
    public static final long n = rx.a.objectFieldOffset(ud0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final wb1 e;
    public gr3 f;
    public final wd0 h;

    public ud0(wd0 wd0Var, wb1 wb1Var) {
        this.h = wd0Var;
        this.e = wb1Var;
    }

    @Override
    public final void l(Throwable th) {
        wb1 wb1Var = this.e;
        if (th != null) {
            ju5 E = wb1Var.E(new pr2(th, false), null);
            if (E != null) {
                wb1Var.e(E);
                vd0 vd0Var = (vd0) rx.a.getObjectVolatile(this, n);
                if (vd0Var != null) {
                    vd0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = wd0.b;
        wd0 wd0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(wd0Var) == 0) {
            sf3[] sf3VarArr = wd0Var.a;
            ArrayList arrayList = new ArrayList(sf3VarArr.length);
            for (sf3 sf3Var : sf3VarArr) {
                arrayList.add(sf3Var.getCompleted());
            }
            wb1Var.resumeWith(arrayList);
        }
    }
}
