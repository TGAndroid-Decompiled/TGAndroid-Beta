package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class rk1 implements ResultCallback {
    public final int a;
    public final sk1 b;

    public rk1(sk1 sk1Var, int i) {
        this.b = sk1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        e38.f(this.a).d(new b31(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
