package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class fh2 implements ResultCallback {
    public final w1c a;
    public final km1 b;

    public fh2(w1c w1cVar, km1 km1Var) {
        this.a = w1cVar;
        this.b = km1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        km1 km1Var;
        e24 e24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            km1Var = this.b;
            if (hasNext) {
                e24Var = (e24) it.next();
            } else {
                km1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(e24Var.c));
        e24Var.k();
        km1Var.onComplete(e24Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
