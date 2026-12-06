package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class gg2 implements ResultCallback {
    public final vg2 a;
    public final jg2 b;

    public gg2(jg2 jg2Var, vg2 vg2Var) {
        this.b = jg2Var;
        this.a = vg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        vg2 vg2Var = this.a;
        if (vg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = vg2Var.d(i | 5);
        jg2 jg2Var = this.b;
        yt7.f(jg2Var.a).d(new cc2(this, d, (byte) 9));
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
