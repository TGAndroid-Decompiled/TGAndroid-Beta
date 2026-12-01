package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class of2 implements ResultCallback {
    public final dg2 a;
    public final rf2 b;

    public of2(rf2 rf2Var, dg2 dg2Var) {
        this.b = rf2Var;
        this.a = dg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        dg2 dg2Var = this.a;
        if (dg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = dg2Var.d(i | 5);
        rf2 rf2Var = this.b;
        or7.f(rf2Var.a).d(new kb2(this, d, (byte) 9));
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
