package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ud0 extends qz5 {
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
            ct8 E = wb1Var.E(new pr2(th, false), null);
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
            rf3[] rf3VarArr = wd0Var.a;
            ArrayList arrayList = new ArrayList(rf3VarArr.length);
            for (rf3 rf3Var : rf3VarArr) {
                arrayList.add(rf3Var.getCompleted());
            }
            wb1Var.resumeWith(arrayList);
        }
    }
}
