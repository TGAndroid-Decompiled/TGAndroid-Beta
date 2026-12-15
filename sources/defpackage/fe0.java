package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class fe0 extends t16 {
    public static final long n = cy.a.objectFieldOffset(fe0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final jc1 e;
    public bs3 f;
    public final he0 h;

    public fe0(he0 he0Var, jc1 jc1Var) {
        this.h = he0Var;
        this.e = jc1Var;
    }

    @Override
    public final void l(Throwable th) {
        jc1 jc1Var = this.e;
        if (th != null) {
            vk9 E = jc1Var.E(new js2(th, false), null);
            if (E != null) {
                jc1Var.e(E);
                ge0 ge0Var = (ge0) cy.a.getObjectVolatile(this, n);
                if (ge0Var != null) {
                    ge0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = he0.b;
        he0 he0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(he0Var) == 0) {
            ng3[] ng3VarArr = he0Var.a;
            ArrayList arrayList = new ArrayList(ng3VarArr.length);
            for (ng3 ng3Var : ng3VarArr) {
                arrayList.add(ng3Var.getCompleted());
            }
            jc1Var.resumeWith(arrayList);
        }
    }
}
