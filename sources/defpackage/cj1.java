package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class cj1 implements ResultCallback {
    public final int a;
    public final dj1 b;

    public cj1(dj1 dj1Var, int i) {
        this.b = dj1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        ru7.f(this.a).d(new i41(this, (List) obj, (byte) 25));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
