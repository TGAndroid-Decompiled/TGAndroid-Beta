package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class vk1 implements ResultCallback {
    public final int a;
    public final wk1 b;

    public vk1(wk1 wk1Var, int i) {
        this.b = wk1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        v28.f(this.a).d(new f31(this, (List) obj, (byte) 27));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
