package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class eg2 implements ResultCallback {
    public final tg2 a;
    public final ig2 b;

    public eg2(ig2 ig2Var, tg2 tg2Var) {
        this.b = ig2Var;
        this.a = tg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        ig2 ig2Var = this.b;
        ex7.f(ig2Var.a).d(new ac2(this, d, (byte) 9));
        ig2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
