package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class hj1 implements ResultCallback {
    public final int a;
    public final ij1 b;

    public hj1(ij1 ij1Var, int i) {
        this.b = ij1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        ex7.f(this.a).d(new a21(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
