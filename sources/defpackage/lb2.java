package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lb2 extends ClickableSpan {
    public final TLRPC.User a;
    public final mb2 b;

    public lb2(mb2 mb2Var, TLRPC.User user) {
        this.b = mb2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        ec2 ec2Var = this.b.a;
        yb2 yb2Var = ec2Var.fb;
        if (yb2Var != null) {
            yb2Var.W(ec2Var, this.a, 0.0f, 0.0f);
        }
    }
}
