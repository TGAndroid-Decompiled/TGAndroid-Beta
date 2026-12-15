package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ed2 extends ClickableSpan {
    public final TLRPC.User a;
    public final fd2 b;

    public ed2(fd2 fd2Var, TLRPC.User user) {
        this.b = fd2Var;
        this.a = user;
    }

    @Override
    public final void onClick(View view) {
        yd2 yd2Var = this.b.a;
        sd2 sd2Var = yd2Var.kb;
        if (sd2Var != null) {
            sd2Var.d0(yd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
