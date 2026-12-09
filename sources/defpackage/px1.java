package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class px1 implements tr0, vd, hw3, m8 {
    public final ChatActivityEnterView a;

    public px1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        zy1 zy1Var;
        int i = ChatActivityEnterView.W7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (zy1Var = (chatActivityEnterView = this.a).O0) != null && zy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void m(de deVar, int i) {
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        ez1 ez1Var = chatActivityEnterView.F0;
        if (ez1Var != null) {
            ez1Var.setText("");
        }
    }

    @Override
    public final void o() {
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.f1(chatActivityEnterView.F0.getTextToUse());
        }
    }
}
