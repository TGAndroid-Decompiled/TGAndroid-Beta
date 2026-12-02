package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final sc2 b;

    public rc2(sc2 sc2Var, TLRPC.User user) {
        this.b = sc2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        ld2 ld2Var = this.b.a;
        fd2 fd2Var = ld2Var.ib;
        if (fd2Var != null) {
            fd2Var.W(ld2Var, this.a, 0.0f, 0.0f);
        }
    }
}
