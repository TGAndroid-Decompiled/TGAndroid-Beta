package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class ve0 extends m26 {
    public static final long n = ny.a.objectFieldOffset(ve0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final mc1 e;
    public us3 f;
    public final xe0 h;

    public ve0(xe0 xe0Var, mc1 mc1Var) {
        this.h = xe0Var;
        this.e = mc1Var;
    }

    @Override
    public final void l(Throwable th) {
        mc1 mc1Var = this.e;
        if (th != null) {
            mv2 E = mc1Var.E(new vr2(th, false), null);
            if (E != null) {
                mc1Var.e(E);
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
            dh3[] dh3VarArr = xe0Var.a;
            ArrayList arrayList = new ArrayList(dh3VarArr.length);
            for (dh3 dh3Var : dh3VarArr) {
                arrayList.add(dh3Var.getCompleted());
            }
            mc1Var.resumeWith(arrayList);
        }
    }
}
