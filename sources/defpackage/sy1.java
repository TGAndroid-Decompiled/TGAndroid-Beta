package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 implements ph9 {
    public final ChatActivityEnterView a;

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void e(int i, View view) {
        if (view instanceof jq0) {
            String command = ((jq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.c()) {
                    dk.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new n11(this, command, (byte) 21), chatActivityEnterView.K4);
                    return;
                }
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var == null || !zv1Var.p5(view)) {
                    dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new nx1(this, command, (byte) 1));
                }
            }
        }
    }
}
