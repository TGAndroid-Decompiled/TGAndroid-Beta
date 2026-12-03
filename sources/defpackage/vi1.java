package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class vi1 implements ResultCallback {
    public final int a;
    public final wi1 b;

    public vi1(wi1 wi1Var, int i) {
        this.b = wi1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        es7.f(this.a).d(new y31(this, (List) obj, (byte) 24));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
