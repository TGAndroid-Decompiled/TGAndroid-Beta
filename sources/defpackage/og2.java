package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class og2 implements ResultCallback {
    public final owb a;
    public final hm1 b;

    public og2(owb owbVar, hm1 hm1Var) {
        this.a = owbVar;
        this.b = hm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        hm1 hm1Var;
        i14 i14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            hm1Var = this.b;
            if (hasNext) {
                i14Var = (i14) it.next();
            } else {
                hm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(i14Var.c));
        i14Var.k();
        hm1Var.onComplete(i14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
