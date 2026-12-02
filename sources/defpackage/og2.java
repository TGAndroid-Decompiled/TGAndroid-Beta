package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class og2 implements ResultCallback {
    public final avb a;
    public final fm1 b;

    public og2(avb avbVar, fm1 fm1Var) {
        this.a = avbVar;
        this.b = fm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        fm1 fm1Var;
        h14 h14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            fm1Var = this.b;
            if (hasNext) {
                h14Var = (h14) it.next();
            } else {
                fm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(h14Var.c));
        h14Var.k();
        fm1Var.onComplete(h14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
