package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class qg2 implements ResultCallback {
    public final hke a;
    public final qm1 b;

    public qg2(hke hkeVar, qm1 qm1Var) {
        this.a = hkeVar;
        this.b = qm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        qm1 qm1Var;
        x24 x24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            qm1Var = this.b;
            if (hasNext) {
                x24Var = (x24) it.next();
            } else {
                qm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(x24Var.c));
        x24Var.l();
        qm1Var.onComplete(x24Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
