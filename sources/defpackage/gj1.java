package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class gj1 implements ResultCallback {
    public final int a;
    public final hj1 b;

    public gj1(hj1 hj1Var, int i) {
        this.b = hj1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        yv7.f(this.a).d(new z11(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
