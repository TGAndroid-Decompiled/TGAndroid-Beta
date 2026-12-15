package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ny1 implements xe9, bk {
    public final ChatActivityEnterView a;

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        cd7 cd7Var = chatActivityEnterView.M0;
        if (cd7Var != null) {
            cd7Var.g();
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
            qyc qycVar = chatActivityEnterView.S1;
            if (qycVar != null) {
                ye9 ye9Var = chatActivityEnterView.i1;
                qycVar.c(Math.round(Math.max(1.0f, (ye9Var.w - ye9Var.s) * ye9Var.r)));
            }
            bm.r(vcVar);
            bm.g3(vcVar, 300L);
        }
    }
}
