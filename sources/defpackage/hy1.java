package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class hy1 implements ee9, ok {
    public final ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        vc7 vc7Var = chatActivityEnterView.P0;
        if (vc7Var != null) {
            vc7Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sd sdVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            hlf hlfVar = chatActivityEnterView.V1;
            if (hlfVar != null) {
                fe9 fe9Var = chatActivityEnterView.l1;
                hlfVar.c(Math.round(Math.max(1.0f, (fe9Var.w - fe9Var.s) * fe9Var.r)));
            }
            nm.r(sdVar);
            nm.i3(sdVar, 300L);
        }
    }
}
