package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ix1 implements k99, hj {
    public final ChatActivityEnterView a;

    public ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        kc kcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            fsc fscVar = chatActivityEnterView.S1;
            if (fscVar != null) {
                l99 l99Var = chatActivityEnterView.i1;
                fscVar.c(Math.round(Math.max(1.0f, (l99Var.w - l99Var.s) * l99Var.r)));
            }
            hl.r(kcVar);
            hl.e3(kcVar, 300L);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        z87 z87Var = chatActivityEnterView.M0;
        if (z87Var != null) {
            z87Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
