package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class hx1 implements la9, qk {
    public final ChatActivityEnterView a;

    public hx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.M1(z, i, i2, 0L, true);
        w97 w97Var = chatActivityEnterView.P0;
        if (w97Var != null) {
            w97Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ud udVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            exf exfVar = chatActivityEnterView.V1;
            if (exfVar != null) {
                ma9 ma9Var = chatActivityEnterView.l1;
                exfVar.c(Math.round(Math.max(1.0f, (ma9Var.w - ma9Var.s) * ma9Var.r)));
            }
            pm.r(udVar);
            pm.i3(udVar, 300L);
        }
    }
}
