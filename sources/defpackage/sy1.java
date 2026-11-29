package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 implements i99 {
    public final ChatActivityEnterView a;

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void d(int i, View view) {
        if (view instanceof cq0) {
            String command = ((cq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.c()) {
                    jk.J(chatActivityEnterView.D3, chatActivityEnterView.F3, new h11(this, command, (byte) 21), chatActivityEnterView.K4);
                    return;
                }
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var == null || !zv1Var.q5(view)) {
                    jk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ox1(this, command, (byte) 1));
                }
            }
        }
    }
}
