package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class eg2 implements ResultCallback {
    public final fsb a;
    public final em1 b;

    public eg2(fsb fsbVar, em1 em1Var) {
        this.a = fsbVar;
        this.b = em1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        em1 em1Var;
        j04 j04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            em1Var = this.b;
            if (hasNext) {
                j04Var = (j04) it.next();
            } else {
                em1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(j04Var.c));
        j04Var.k();
        em1Var.onComplete(j04Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
