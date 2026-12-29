package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class rg2 implements ResultCallback {
    public final fne a;
    public final rm1 b;

    public rg2(fne fneVar, rm1 rm1Var) {
        this.a = fneVar;
        this.b = rm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        rm1 rm1Var;
        y24 y24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            rm1Var = this.b;
            if (hasNext) {
                y24Var = (y24) it.next();
            } else {
                rm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(y24Var.c));
        y24Var.l();
        rm1Var.onComplete(y24Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
