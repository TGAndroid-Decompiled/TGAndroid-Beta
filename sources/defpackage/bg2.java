package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements ResultCallback {
    public final qg2 a;
    public final eg2 b;

    public bg2(eg2 eg2Var, qg2 qg2Var) {
        this.b = eg2Var;
        this.a = qg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        qg2 qg2Var = this.a;
        if (qg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = qg2Var.d(i | 5);
        eg2 eg2Var = this.b;
        rt7.f(eg2Var.a).d(new xb2(this, d, (byte) 9));
        eg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
