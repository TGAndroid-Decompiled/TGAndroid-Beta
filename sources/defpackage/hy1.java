package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class hy1 implements nc9, pj {
    public final ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sc scVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            uvc uvcVar = chatActivityEnterView.S1;
            if (uvcVar != null) {
                oc9 oc9Var = chatActivityEnterView.i1;
                uvcVar.c(Math.round(Math.max(1.0f, (oc9Var.w - oc9Var.s) * oc9Var.r)));
            }
            pl.r(scVar);
            pl.f3(scVar, 300L);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        eb7 eb7Var = chatActivityEnterView.M0;
        if (eb7Var != null) {
            eb7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
