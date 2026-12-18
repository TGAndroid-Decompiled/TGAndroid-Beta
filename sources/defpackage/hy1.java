package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hy1 implements ks0, wd, jz3, m8 {
    public final ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void i() {
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.V0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        tz1 tz1Var;
        float f = ChatActivityEnterView.j9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (tz1Var = (chatActivityEnterView = this.a).R0) != null && tz1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        yz1 yz1Var = chatActivityEnterView.I0;
        if (yz1Var != null) {
            yz1Var.setText("");
        }
    }
}
