package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;
public final class ny1 implements rd9, ak {
    public final ChatActivityEnterView a;

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        uc ucVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (!z) {
            mwc mwcVar = chatActivityEnterView.S1;
            if (mwcVar != null) {
                sd9 sd9Var = chatActivityEnterView.i1;
                mwcVar.c(Math.round(Math.max(1.0f, (sd9Var.w - sd9Var.s) * sd9Var.r)));
            }
            am.r(ucVar);
            am.g3(ucVar, 300L);
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        dc7 dc7Var = chatActivityEnterView.M0;
        if (dc7Var != null) {
            dc7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
