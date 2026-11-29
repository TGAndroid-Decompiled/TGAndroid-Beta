package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ic2 extends ClickableSpan {
    public final TLRPC.User a;
    public final jc2 b;

    public ic2(jc2 jc2Var, TLRPC.User user) {
        this.b = jc2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        bd2 bd2Var = this.b.a;
        vc2 vc2Var = bd2Var.fb;
        if (vc2Var != null) {
            vc2Var.W(bd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
