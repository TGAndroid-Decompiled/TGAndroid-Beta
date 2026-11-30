package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ue2 implements ResultCallback {
    public final kf2 a;
    public final ye2 b;

    public ue2(ye2 ye2Var, kf2 kf2Var) {
        this.b = ye2Var;
        this.a = kf2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        ye2 ye2Var = this.b;
        lq7.f(ye2Var.a).d(new ma2(this, d, (byte) 9));
        ye2Var.U1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
