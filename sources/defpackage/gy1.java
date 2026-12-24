package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class gy1 implements ug9, bk {
    public final ChatActivityEnterView a;

    public gy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        fe7 fe7Var = chatActivityEnterView.M0;
        if (fe7Var != null) {
            fe7Var.g();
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
            z1d z1dVar = chatActivityEnterView.S1;
            if (z1dVar != null) {
                vg9 vg9Var = chatActivityEnterView.i1;
                z1dVar.c(Math.round(Math.max(1.0f, (vg9Var.w - vg9Var.s) * vg9Var.r)));
            }
            bm.r(vcVar);
            bm.h3(vcVar, 300L);
        }
    }
}
