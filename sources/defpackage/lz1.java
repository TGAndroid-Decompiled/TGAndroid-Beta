package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class lz1 implements ul9, ck {
    public final ChatActivityEnterView a;

    public lz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.H1(z, i, i2, 0L, true);
        ui7 ui7Var = chatActivityEnterView.P0;
        if (ui7Var != null) {
            ui7Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        vc vcVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            b9d b9dVar = chatActivityEnterView.V1;
            if (b9dVar != null) {
                vl9 vl9Var = chatActivityEnterView.l1;
                b9dVar.c(Math.round(Math.max(1.0f, (vl9Var.w - vl9Var.s) * vl9Var.r)));
            }
            cm.r(vcVar);
            cm.g3(vcVar, 300L);
        }
    }
}
