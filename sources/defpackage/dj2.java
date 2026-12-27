package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class dj2 implements ResultCallback {
    public final vsd a;
    public final bo1 b;

    public dj2(vsd vsdVar, bo1 bo1Var) {
        this.a = vsdVar;
        this.b = bo1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        bo1 bo1Var;
        b64 b64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            bo1Var = this.b;
            if (hasNext) {
                b64Var = (b64) it.next();
            } else {
                bo1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(b64Var.c));
        b64Var.l();
        bo1Var.onComplete(b64Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
