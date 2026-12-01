package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class gd0 extends ky5 {
    public static final long n = dx.a.objectFieldOffset(gd0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final jb1 e;
    public kq3 f;
    public final id0 h;

    public gd0(id0 id0Var, jb1 jb1Var) {
        this.h = id0Var;
        this.e = jb1Var;
    }

    @Override
    public final void l(Throwable th) {
        jb1 jb1Var = this.e;
        if (th != null) {
            yd3 E = jb1Var.E(new br2(th, false), null);
            if (E != null) {
                jb1Var.e(E);
                hd0 hd0Var = (hd0) dx.a.getObjectVolatile(this, n);
                if (hd0Var != null) {
                    hd0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = id0.b;
        id0 id0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(id0Var) == 0) {
            ye3[] ye3VarArr = id0Var.a;
            ArrayList arrayList = new ArrayList(ye3VarArr.length);
            for (ye3 ye3Var : ye3VarArr) {
                arrayList.add(ye3Var.getCompleted());
            }
            jb1Var.resumeWith(arrayList);
        }
    }
}
