package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class aj1 implements ResultCallback {
    public final int a;
    public final bj1 b;

    public aj1(bj1 bj1Var, int i) {
        this.b = bj1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        yt7.f(this.a).d(new d41(this, (List) obj, (byte) 24));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
