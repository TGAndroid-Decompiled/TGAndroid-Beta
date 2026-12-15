package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class sg2 implements ResultCallback {
    public final hh2 a;
    public final vg2 b;

    public sg2(vg2 vg2Var, hh2 hh2Var) {
        this.b = vg2Var;
        this.a = hh2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        hh2 hh2Var = this.a;
        if (hh2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = hh2Var.d(i | 5);
        vg2 vg2Var = this.b;
        uv7.f(vg2Var.a).d(new kc2(this, d, (byte) 8));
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
