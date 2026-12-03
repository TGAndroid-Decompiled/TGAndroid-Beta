package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements ResultCallback {
    public final rg2 a;
    public final fg2 b;

    public bg2(fg2 fg2Var, rg2 rg2Var) {
        this.b = fg2Var;
        this.a = rg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        fg2 fg2Var = this.b;
        es7.f(fg2Var.a).d(new yb2(this, d, (byte) 8));
        fg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
