package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements ResultCallback {
    public final fub a;
    public final sl1 b;

    public bg2(fub fubVar, sl1 sl1Var) {
        this.a = fubVar;
        this.b = sl1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        sl1 sl1Var;
        n04 n04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sl1Var = this.b;
            if (hasNext) {
                n04Var = (n04) it.next();
            } else {
                sl1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(n04Var.c));
        n04Var.k();
        sl1Var.onComplete(n04Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
