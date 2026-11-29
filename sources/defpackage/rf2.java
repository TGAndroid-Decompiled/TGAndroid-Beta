package defpackage;

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class rf2 implements ResultCallback {
    public final gg2 a;
    public final uf2 b;

    public rf2(uf2 uf2Var, gg2 gg2Var) {
        this.b = uf2Var;
        this.a = gg2Var;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        Void r6 = (Void) obj;
        gg2 gg2Var = this.a;
        if (gg2Var.f.c) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList d = gg2Var.d(i | 5);
        uf2 uf2Var = this.b;
        op7.f(uf2Var.a).d(new hb2(this, d, (byte) 11));
        uf2Var.U1 = false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override
    public final void onError(Throwable th) {
    }
}
