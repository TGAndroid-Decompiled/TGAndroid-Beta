package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class i02 implements kn9 {
    public final ChatActivityEnterView a;

    public i02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof as0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((as0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
