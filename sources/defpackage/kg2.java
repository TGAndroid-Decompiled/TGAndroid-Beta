package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class kg2 implements ResultCallback {
    public final zg2 a;
    public final ng2 b;

    public kg2(ng2 ng2Var, zg2 zg2Var) {
        this.b = ng2Var;
        this.a = zg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        zg2 zg2Var = this.a;
        if (zg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = zg2Var.d(i | 5);
        ng2 ng2Var = this.b;
        dv7.f(ng2Var.a).d(new dc2(this, d, (byte) 10));
        ng2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
