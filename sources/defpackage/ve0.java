package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ve0 extends l26 {
    public static final long n = ny.a.objectFieldOffset(ve0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final lc1 e;
    public ts3 f;
    public final xe0 h;

    public ve0(xe0 xe0Var, lc1 lc1Var) {
        this.h = xe0Var;
        this.e = lc1Var;
    }

    @Override
    public final void l(Throwable th) {
        lc1 lc1Var = this.e;
        if (th != null) {
            lv2 E = lc1Var.E(new ur2(th, false), null);
            if (E != null) {
                lc1Var.e(E);
                we0 we0Var = (we0) ny.a.getObjectVolatile(this, n);
                if (we0Var != null) {
                    we0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xe0.b;
        xe0 xe0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(xe0Var) == 0) {
            ch3[] ch3VarArr = xe0Var.a;
            ArrayList arrayList = new ArrayList(ch3VarArr.length);
            for (ch3 ch3Var : ch3VarArr) {
                arrayList.add(ch3Var.getCompleted());
            }
            lc1Var.resumeWith(arrayList);
        }
    }
}
