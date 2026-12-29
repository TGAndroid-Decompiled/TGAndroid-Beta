package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 implements qg9 {
    public final ChatActivityEnterView a;

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void f(int i, View view) {
        if (view instanceof yq0) {
            String command = ((yq0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.e()) {
                    qk.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new z11(this, command, (byte) 21), chatActivityEnterView.N4);
                    return;
                }
                yv1 yv1Var = chatActivityEnterView.H3;
                if (yv1Var == null || !yv1Var.x5(view)) {
                    qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ox1(this, command, (byte) 1));
                }
            }
        }
    }
}
