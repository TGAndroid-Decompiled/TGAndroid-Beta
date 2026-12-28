package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class dg2 implements ResultCallback {
    public final sg2 a;
    public final hg2 b;

    public dg2(hg2 hg2Var, sg2 sg2Var) {
        this.b = hg2Var;
        this.a = sg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        hg2 hg2Var = this.b;
        yv7.f(hg2Var.a).d(new zb2(this, d, (byte) 9));
        hg2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
