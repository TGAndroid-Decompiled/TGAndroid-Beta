package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class bd2 extends ClickableSpan {
    public final TLRPC.User a;
    public final cd2 b;

    public bd2(cd2 cd2Var, TLRPC.User user) {
        this.b = cd2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        vd2 vd2Var = this.b.a;
        pd2 pd2Var = vd2Var.hb;
        if (pd2Var != null) {
            pd2Var.V(vd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
