package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tw1 implements wq0, ed, ev3, k8 {
    public final ChatActivityEnterView a;

    public tw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void e() {
        int i = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        cy1 cy1Var;
        int i = ChatActivityEnterView.X7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cy1Var = (chatActivityEnterView = this.a).O0) != null && cy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        iy1 iy1Var = chatActivityEnterView.F0;
        if (iy1Var != null) {
            iy1Var.setText("");
        }
    }
}
