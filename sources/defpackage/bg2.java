package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements ResultCallback {
    public final hub a;
    public final sl1 b;

    public bg2(hub hubVar, sl1 sl1Var) {
        this.a = hubVar;
        this.b = sl1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        sl1 sl1Var;
        m04 m04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sl1Var = this.b;
            if (hasNext) {
                m04Var = (m04) it.next();
            } else {
                sl1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(m04Var.c));
        m04Var.k();
        sl1Var.onComplete(m04Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
