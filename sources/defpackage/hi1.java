package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class hi1 implements ResultCallback {
    public final int a;
    public final ii1 b;

    public hi1(ii1 ii1Var, int i) {
        this.b = ii1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        kr7.f(this.a).d(new l31(this, (List) obj, (byte) 24));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
