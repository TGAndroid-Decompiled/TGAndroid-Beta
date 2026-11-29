package defpackage;

import android.widget.Toast;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ti1 implements ResultCallback {
    public final int a;
    public final ui1 b;

    public ti1(ui1 ui1Var, int i) {
        this.b = ui1Var;
        this.a = i;
    }

    @Override
    public final void onComplete(Object obj) {
        op7.f(this.a).d(new z31(this, (List) obj, (byte) 25));
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
