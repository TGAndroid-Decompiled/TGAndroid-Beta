package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dd2 extends ClickableSpan {
    public final TLRPC.User a;
    public final ed2 b;

    public dd2(ed2 ed2Var, TLRPC.User user) {
        this.b = ed2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        yd2 yd2Var = this.b.a;
        rd2 rd2Var = yd2Var.kb;
        if (rd2Var != null) {
            rd2Var.c0(yd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
