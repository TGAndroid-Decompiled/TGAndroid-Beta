package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final tc2 b;

    public sc2(tc2 tc2Var, TLRPC.User user) {
        this.b = tc2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        md2 md2Var = this.b.a;
        gd2 gd2Var = md2Var.ib;
        if (gd2Var != null) {
            gd2Var.W(md2Var, this.a, 0.0f, 0.0f);
        }
    }
}
