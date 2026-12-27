package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class af2 extends ClickableSpan {
    public final TLRPC.User a;
    public final bf2 b;

    public af2(bf2 bf2Var, TLRPC.User user) {
        this.b = bf2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        wf2 wf2Var = this.b.a;
        pf2 pf2Var = wf2Var.rb;
        if (pf2Var != null) {
            pf2Var.X(wf2Var, this.a, 0.0f, 0.0f);
        }
    }
}
