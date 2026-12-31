package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ix1 implements hb9 {
    public final ChatActivityEnterView a;

    public ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof qq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((qq0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
