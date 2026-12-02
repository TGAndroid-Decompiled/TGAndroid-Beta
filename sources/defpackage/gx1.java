package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gx1 implements ir0, md, xv3, k8 {
    public final ChatActivityEnterView a;

    public gx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        py1 py1Var;
        int i = ChatActivityEnterView.Y7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (py1Var = (chatActivityEnterView = this.a).O0) != null && py1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        vy1 vy1Var = chatActivityEnterView.F0;
        if (vy1Var != null) {
            vy1Var.setText("");
        }
    }

    @Override
    public final void o() {
        int i = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }
}
