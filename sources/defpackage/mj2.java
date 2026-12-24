package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class mj2 implements ResultCallback {
    public final s9c a;
    public final ho1 b;

    public mj2(s9c s9cVar, ho1 ho1Var) {
        this.a = s9cVar;
        this.b = ho1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        ho1 ho1Var;
        h64 h64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            ho1Var = this.b;
            if (hasNext) {
                h64Var = (h64) it.next();
            } else {
                ho1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(h64Var.c));
        h64Var.l();
        ho1Var.onComplete(h64Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
