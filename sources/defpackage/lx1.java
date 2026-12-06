package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lx1 implements or0, td, dw3, m8 {
    public final ChatActivityEnterView a;

    public lx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        uy1 uy1Var;
        int i = ChatActivityEnterView.W7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (uy1Var = (chatActivityEnterView = this.a).O0) != null && uy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void n() {
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.f1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var != null) {
            az1Var.setText("");
        }
    }
}
