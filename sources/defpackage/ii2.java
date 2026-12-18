package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ii2 implements ResultCallback {
    public final r7c a;
    public final jn1 b;

    public ii2(r7c r7cVar, jn1 jn1Var) {
        this.a = r7cVar;
        this.b = jn1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        jn1 jn1Var;
        a54 a54Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            jn1Var = this.b;
            if (hasNext) {
                a54Var = (a54) it.next();
            } else {
                jn1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(a54Var.c));
        a54Var.k();
        jn1Var.onComplete(a54Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
