package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 implements sg9 {
    public final ChatActivityEnterView a;

    public jy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof yq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((yq0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
