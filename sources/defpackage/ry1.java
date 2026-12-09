package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ry1 implements ae9, bk {
    public final ChatActivityEnterView a;

    public ry1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        pc7 pc7Var = chatActivityEnterView.M0;
        if (pc7Var != null) {
            pc7Var.g();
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
            vwc vwcVar = chatActivityEnterView.S1;
            if (vwcVar != null) {
                be9 be9Var = chatActivityEnterView.i1;
                vwcVar.c(Math.round(Math.max(1.0f, (be9Var.w - be9Var.s) * be9Var.r)));
            }
            bm.r(vcVar);
            bm.g3(vcVar, 300L);
        }
    }
}
