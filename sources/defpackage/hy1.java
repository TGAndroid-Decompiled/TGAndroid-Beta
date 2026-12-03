package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class hy1 implements eb9, oj {
    public final ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rc rcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            euc eucVar = chatActivityEnterView.S1;
            if (eucVar != null) {
                fb9 fb9Var = chatActivityEnterView.i1;
                eucVar.c(Math.round(Math.max(1.0f, (fb9Var.w - fb9Var.s) * fb9Var.r)));
            }
            ol.r(rcVar);
            ol.e3(rcVar, 300L);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        sa7 sa7Var = chatActivityEnterView.M0;
        if (sa7Var != null) {
            sa7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
