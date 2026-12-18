package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class vh2 implements ResultCallback {
    public final ki2 a;
    public final yh2 b;

    public vh2(yh2 yh2Var, ki2 ki2Var) {
        this.b = yh2Var;
        this.a = ki2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        ki2 ki2Var = this.a;
        if (ki2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = ki2Var.d(i | 5);
        yh2 yh2Var = this.b;
        v18.f(yh2Var.a).d(new nd2(this, d, (byte) 9));
        yh2Var.T1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
