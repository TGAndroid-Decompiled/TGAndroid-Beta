package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hz1 implements jt0, we, p04, m8 {
    public final ChatActivityEnterView a;

    public hz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        p02 p02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (p02Var = (chatActivityEnterView = this.a).R0) != null && p02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override
    public final void u() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.V0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        u02 u02Var = chatActivityEnterView.I0;
        if (u02Var != null) {
            u02Var.setText("");
        }
    }
}
