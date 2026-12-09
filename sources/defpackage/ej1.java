package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ej1 implements ResultCallback {
    public final int a;
    public final fj1 b;

    public ej1(fj1 fj1Var, int i) {
        this.b = fj1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        dv7.f(this.a).d(new i41(this, (List) obj, (byte) 25));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
