package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class tg2 implements ResultCallback {
    public final vwb a;
    public final nm1 b;

    public tg2(vwb vwbVar, nm1 nm1Var) {
        this.a = vwbVar;
        this.b = nm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        nm1 nm1Var;
        m14 m14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            nm1Var = this.b;
            if (hasNext) {
                m14Var = (m14) it.next();
            } else {
                nm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(m14Var.c));
        m14Var.k();
        nm1Var.onComplete(m14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
