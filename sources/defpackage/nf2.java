package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class nf2 implements ResultCallback {
    public final dg2 a;
    public final rf2 b;

    public nf2(rf2 rf2Var, dg2 dg2Var) {
        this.b = rf2Var;
        this.a = dg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        rf2 rf2Var = this.b;
        nr7.f(rf2Var.a).d(new kb2(this, d, (byte) 8));
        rf2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
