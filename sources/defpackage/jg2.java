package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class jg2 implements ResultCallback {
    public final yg2 a;
    public final mg2 b;

    public jg2(mg2 mg2Var, yg2 yg2Var) {
        this.b = mg2Var;
        this.a = yg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        yg2 yg2Var = this.a;
        if (yg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = yg2Var.d(i | 5);
        mg2 mg2Var = this.b;
        ru7.f(mg2Var.a).d(new bc2(this, d, (byte) 10));
        mg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
