package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class rg2 implements ResultCallback {
    public final hh2 a;
    public final vg2 b;

    public rg2(vg2 vg2Var, hh2 hh2Var) {
        this.b = vg2Var;
        this.a = hh2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        vg2 vg2Var = this.b;
        rv7.f(vg2Var.a).d(new kc2(this, d, (byte) 7));
        vg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
