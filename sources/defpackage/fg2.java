package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class fg2 implements ResultCallback {
    public final vg2 a;
    public final jg2 b;

    public fg2(jg2 jg2Var, vg2 vg2Var) {
        this.b = jg2Var;
        this.a = vg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        jg2 jg2Var = this.b;
        yt7.f(jg2Var.a).d(new cc2(this, d, (byte) 8));
        jg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
