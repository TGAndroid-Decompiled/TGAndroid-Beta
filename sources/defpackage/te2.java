package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class te2 implements ResultCallback {
    public final jf2 a;
    public final xe2 b;

    public te2(xe2 xe2Var, jf2 jf2Var) {
        this.b = xe2Var;
        this.a = jf2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        xe2 xe2Var = this.b;
        ep7.f(xe2Var.a).d(new la2(this, d, (byte) 9));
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
