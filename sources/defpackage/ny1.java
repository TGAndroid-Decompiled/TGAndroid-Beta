package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ny1 implements we9, bk {
    public final ChatActivityEnterView a;

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        bd7 bd7Var = chatActivityEnterView.M0;
        if (bd7Var != null) {
            bd7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        vc vcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            oyc oycVar = chatActivityEnterView.S1;
            if (oycVar != null) {
                xe9 xe9Var = chatActivityEnterView.i1;
                oycVar.c(Math.round(Math.max(1.0f, (xe9Var.w - xe9Var.s) * xe9Var.r)));
            }
            bm.r(vcVar);
            bm.g3(vcVar, 300L);
        }
    }
}
