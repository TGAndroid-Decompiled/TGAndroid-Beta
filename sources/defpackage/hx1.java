package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hx1 implements jr0, nd, yv3, k8 {
    public final ChatActivityEnterView a;

    public hx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        qy1 qy1Var;
        int i = ChatActivityEnterView.Y7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (qy1Var = (chatActivityEnterView = this.a).O0) != null && qy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        wy1 wy1Var = chatActivityEnterView.F0;
        if (wy1Var != null) {
            wy1Var.setText("");
        }
    }

    @Override
    public final void o() {
        int i = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }
}
