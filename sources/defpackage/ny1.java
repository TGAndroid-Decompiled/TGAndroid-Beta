package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ny1 implements te9, bk {
    public final ChatActivityEnterView a;

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        yc7 yc7Var = chatActivityEnterView.M0;
        if (yc7Var != null) {
            yc7Var.g();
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
            fyc fycVar = chatActivityEnterView.S1;
            if (fycVar != null) {
                ue9 ue9Var = chatActivityEnterView.i1;
                fycVar.c(Math.round(Math.max(1.0f, (ue9Var.w - ue9Var.s) * ue9Var.r)));
            }
            bm.r(vcVar);
            bm.g3(vcVar, 300L);
        }
    }
}
