package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ve2 implements ResultCallback {
    public final kf2 a;
    public final ye2 b;

    public ve2(ye2 ye2Var, kf2 kf2Var) {
        this.b = ye2Var;
        this.a = kf2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        kf2 kf2Var = this.a;
        if (kf2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = kf2Var.d(i | 5);
        ye2 ye2Var = this.b;
        lq7.f(ye2Var.a).d(new ma2(this, d, (byte) 10));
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
