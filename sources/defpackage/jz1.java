package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jz1 implements kt0, we, r04, m8 {
    public final ChatActivityEnterView a;

    public jz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        r02 r02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r02Var = (chatActivityEnterView = this.a).R0) != null && r02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override
    public final void u() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.W0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        w02 w02Var = chatActivityEnterView.I0;
        if (w02Var != null) {
            w02Var.setText("");
        }
    }
}
