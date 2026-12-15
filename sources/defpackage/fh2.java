package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class fh2 implements ResultCallback {
    public final czb a;
    public final om1 b;

    public fh2(czb czbVar, om1 om1Var) {
        this.a = czbVar;
        this.b = om1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        om1 om1Var;
        c24 c24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            om1Var = this.b;
            if (hasNext) {
                c24Var = (c24) it.next();
            } else {
                om1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(c24Var.c));
        c24Var.k();
        om1Var.onComplete(c24Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
