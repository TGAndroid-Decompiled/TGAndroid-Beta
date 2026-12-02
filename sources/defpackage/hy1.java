package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class hy1 implements fb9, oj {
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
            fuc fucVar = chatActivityEnterView.S1;
            if (fucVar != null) {
                gb9 gb9Var = chatActivityEnterView.i1;
                fucVar.c(Math.round(Math.max(1.0f, (gb9Var.w - gb9Var.s) * gb9Var.r)));
            }
            ol.r(rcVar);
            ol.e3(rcVar, 300L);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        ta7 ta7Var = chatActivityEnterView.M0;
        if (ta7Var != null) {
            ta7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
