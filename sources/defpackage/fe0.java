package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class fe0 extends j26 {
    public static final long n = cy.a.objectFieldOffset(fe0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final gc1 e;
    public hs3 f;
    public final he0 h;

    public fe0(he0 he0Var, gc1 gc1Var) {
        this.h = he0Var;
        this.e = gc1Var;
    }

    @Override
    public final void l(Throwable th) {
        gc1 gc1Var = this.e;
        if (th != null) {
            kf3 E = gc1Var.E(new hs2(th, false), null);
            if (E != null) {
                gc1Var.e(E);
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
            kg3[] kg3VarArr = he0Var.a;
            ArrayList arrayList = new ArrayList(kg3VarArr.length);
            for (kg3 kg3Var : kg3VarArr) {
                arrayList.add(kg3Var.getCompleted());
            }
            gc1Var.resumeWith(arrayList);
        }
    }
}
