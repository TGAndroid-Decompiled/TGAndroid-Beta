package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class cz1 implements ft0, ve, m04, m8 {
    public final ChatActivityEnterView a;

    public cz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void h() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.K0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        k02 k02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (k02Var = (chatActivityEnterView = this.a).R0) != null && k02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        p02 p02Var = chatActivityEnterView.I0;
        if (p02Var != null) {
            p02Var.setText("");
        }
    }
}
