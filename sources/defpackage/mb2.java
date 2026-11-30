package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mb2 extends ClickableSpan {
    public final TLRPC.User a;
    public final nb2 b;

    public mb2(nb2 nb2Var, TLRPC.User user) {
        this.b = nb2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        fc2 fc2Var = this.b.a;
        zb2 zb2Var = fc2Var.fb;
        if (zb2Var != null) {
            zb2Var.W(fc2Var, this.a, 0.0f, 0.0f);
        }
    }
}
