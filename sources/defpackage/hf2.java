package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hf2 extends ClickableSpan {
    public final TLRPC.User a;
    public final if2 b;

    public hf2(if2 if2Var, TLRPC.User user) {
        this.b = if2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        dg2 dg2Var = this.b.a;
        wf2 wf2Var = dg2Var.rb;
        if (wf2Var != null) {
            wf2Var.U(dg2Var, this.a, 0.0f, 0.0f);
        }
    }
}
