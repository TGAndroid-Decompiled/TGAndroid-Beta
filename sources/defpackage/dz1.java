package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dz1 implements ve9 {
    public final ChatActivityEnterView a;

    public dz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void d(int i, View view) {
        if (view instanceof kq0) {
            String command = ((kq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.c()) {
                    dk.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new q11(this, command, (byte) 21), chatActivityEnterView.K4);
                    return;
                }
                kw1 kw1Var = chatActivityEnterView.E3;
                if (kw1Var == null || !kw1Var.q5(view)) {
                    dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new xx1(this, command, (byte) 1));
                }
            }
        }
    }
}
