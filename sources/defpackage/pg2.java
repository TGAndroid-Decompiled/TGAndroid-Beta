package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class pg2 implements ResultCallback {
    public final zub a;
    public final gm1 b;

    public pg2(zub zubVar, gm1 gm1Var) {
        this.a = zubVar;
        this.b = gm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        gm1 gm1Var;
        i14 i14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gm1Var = this.b;
            if (hasNext) {
                i14Var = (i14) it.next();
            } else {
                gm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(i14Var.c));
        i14Var.k();
        gm1Var.onComplete(i14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
