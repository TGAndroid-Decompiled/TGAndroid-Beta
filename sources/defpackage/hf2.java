package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class hf2 implements ResultCallback {
    public final srb a;
    public final gl1 b;

    public hf2(srb srbVar, gl1 gl1Var) {
        this.a = srbVar;
        this.b = gl1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        gl1 gl1Var;
        nz3 nz3Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gl1Var = this.b;
            if (hasNext) {
                nz3Var = (nz3) it.next();
            } else {
                gl1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(nz3Var.c));
        nz3Var.k();
        gl1Var.onComplete(nz3Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
