package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hx1 implements lr0, fe, ev3, k8 {
    public final ChatActivityEnterView a;

    public hx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void c() {
        int i = ChatActivityEnterView.f8;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        oy1 oy1Var;
        int i = ChatActivityEnterView.f8;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (oy1Var = (chatActivityEnterView = this.a).O0) != null && oy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2 = ChatActivityEnterView.f8;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.T();
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null) {
            ty1Var.setText("");
        }
    }
}
