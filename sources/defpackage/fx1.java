package defpackage;

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 implements sr0, vd, xw3, m8 {
    public final ChatActivityEnterView a;

    public fx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        oy1 oy1Var;
        int i = ChatActivityEnterView.V7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (oy1Var = (chatActivityEnterView = this.a).O0) != null && oy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override
    public final void p() {
        int i = ChatActivityEnterView.V7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.O0(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override
    public final void u(de deVar, int i) {
        int i2 = ChatActivityEnterView.V7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null) {
            ty1Var.setText("");
        }
    }
}
