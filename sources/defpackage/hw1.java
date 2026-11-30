package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hw1 implements lq0, ed, fu3, k8 {
    public final ChatActivityEnterView a;

    public hw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void c() {
        int i = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.d1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        qx1 qx1Var;
        int i = ChatActivityEnterView.X7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (qx1Var = (chatActivityEnterView = this.a).O0) != null && qx1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.T();
        wx1 wx1Var = chatActivityEnterView.F0;
        if (wx1Var != null) {
            wx1Var.setText("");
        }
    }
}
