package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class pi2 implements ResultCallback {
    public final fj2 a;
    public final ti2 b;

    public pi2(ti2 ti2Var, fj2 fj2Var) {
        this.b = ti2Var;
        this.a = fj2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        fj2 fj2Var = this.a;
        if (fj2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = fj2Var.d(i | 5);
        ti2 ti2Var = this.b;
        e38.f(ti2Var.a).d(new ce2(this, d, (byte) 10));
        ti2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
