package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class kj2 implements ResultCallback {
    public final k8c a;
    public final fo1 b;

    public kj2(k8c k8cVar, fo1 fo1Var) {
        this.a = k8cVar;
        this.b = fo1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        fo1 fo1Var;
        f64 f64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            fo1Var = this.b;
            if (hasNext) {
                f64Var = (f64) it.next();
            } else {
                fo1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(f64Var.c));
        f64Var.l();
        fo1Var.onComplete(f64Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
