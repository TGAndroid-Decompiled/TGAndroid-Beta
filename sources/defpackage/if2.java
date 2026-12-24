package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class if2 extends ClickableSpan {
    public final TLRPC.User a;
    public final jf2 b;

    public if2(jf2 jf2Var, TLRPC.User user) {
        this.b = jf2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        eg2 eg2Var = this.b.a;
        xf2 xf2Var = eg2Var.rb;
        if (xf2Var != null) {
            xf2Var.V(eg2Var, this.a, 0.0f, 0.0f);
        }
    }
}
