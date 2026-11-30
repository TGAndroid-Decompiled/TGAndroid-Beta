package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class if2 implements ResultCallback {
    public final atb a;
    public final gl1 b;

    public if2(atb atbVar, gl1 gl1Var) {
        this.a = atbVar;
        this.b = gl1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        gl1 gl1Var;
        qz3 qz3Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gl1Var = this.b;
            if (hasNext) {
                qz3Var = (qz3) it.next();
            } else {
                gl1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(qz3Var.c));
        qz3Var.k();
        gl1Var.onComplete(qz3Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
