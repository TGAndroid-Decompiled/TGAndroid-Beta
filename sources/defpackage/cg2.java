package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class cg2 implements ResultCallback {
    public final rg2 a;
    public final fg2 b;

    public cg2(fg2 fg2Var, rg2 rg2Var) {
        this.b = fg2Var;
        this.a = rg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        rg2 rg2Var = this.a;
        if (rg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = rg2Var.d(i | 5);
        fg2 fg2Var = this.b;
        es7.f(fg2Var.a).d(new yb2(this, d, (byte) 9));
        fg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
