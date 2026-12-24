package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class k02 implements ko9 {
    public final ChatActivityEnterView a;

    public k02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof bs0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((bs0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
