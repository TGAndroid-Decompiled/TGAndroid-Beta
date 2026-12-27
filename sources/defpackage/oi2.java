package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class oi2 implements ResultCallback {
    public final fj2 a;
    public final ti2 b;

    public oi2(ti2 ti2Var, fj2 fj2Var) {
        this.b = ti2Var;
        this.a = fj2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        ti2 ti2Var = this.b;
        e38.f(ti2Var.a).d(new ce2(this, d, (byte) 9));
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
