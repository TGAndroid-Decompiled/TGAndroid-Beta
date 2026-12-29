package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ix1 implements hs0, re, mx3, k8 {
    public final ChatActivityEnterView a;

    public ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void l() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.I0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        qy1 qy1Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (qy1Var = (chatActivityEnterView = this.a).R0) != null && qy1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.W();
        vy1 vy1Var = chatActivityEnterView.I0;
        if (vy1Var != null) {
            vy1Var.setText("");
        }
    }
}
