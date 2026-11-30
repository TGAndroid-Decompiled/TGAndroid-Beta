package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ue2 implements ResultCallback {
    public final jf2 a;
    public final xe2 b;

    public ue2(xe2 xe2Var, jf2 jf2Var) {
        this.b = xe2Var;
        this.a = jf2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        jf2 jf2Var = this.a;
        if (jf2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = jf2Var.d(i | 5);
        xe2 xe2Var = this.b;
        ep7.f(xe2Var.a).d(new la2(this, d, (byte) 10));
        xe2Var.U1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
