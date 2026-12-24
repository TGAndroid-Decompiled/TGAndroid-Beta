package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v02 implements io9 {
    public final ChatActivityEnterView a;

    public v02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final void d(int i, View view) {
        if (view instanceof bs0) {
            String command = ((bs0) view).getCommand();
            if (!TextUtils.isEmpty(command)) {
                ChatActivityEnterView chatActivityEnterView = this.a;
                if (chatActivityEnterView.d()) {
                    el.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new g31(this, command, (byte) 21), chatActivityEnterView.N4);
                    return;
                }
                yx1 yx1Var = chatActivityEnterView.H3;
                if (yx1Var == null || !yx1Var.w5(view)) {
                    el.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new ww1(this, command, (byte) 2));
                }
            }
        }
    }
}
