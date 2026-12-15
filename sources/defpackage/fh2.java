package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class fh2 implements ResultCallback {
    public final nzb a;
    public final om1 b;

    public fh2(nzb nzbVar, om1 om1Var) {
        this.a = nzbVar;
        this.b = om1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        om1 om1Var;
        f24 f24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            om1Var = this.b;
            if (hasNext) {
                f24Var = (f24) it.next();
            } else {
                om1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(f24Var.c));
        f24Var.k();
        om1Var.onComplete(f24Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
