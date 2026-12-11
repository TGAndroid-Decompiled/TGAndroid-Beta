package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class ig2 implements ResultCallback {
    public final yg2 a;
    public final mg2 b;

    public ig2(mg2 mg2Var, yg2 yg2Var) {
        this.b = mg2Var;
        this.a = yg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        List list = (List) obj;
        ArrayList d = this.a.d(7);
        mg2 mg2Var = this.b;
        ru7.f(mg2Var.a).d(new bc2(this, d, (byte) 9));
        mg2Var.Q1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
