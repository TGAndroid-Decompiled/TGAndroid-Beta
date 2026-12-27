package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class d02 implements eo9 {
    public final ChatActivityEnterView a;

    public d02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean e(int i, View view) {
        if (view instanceof wr0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((wr0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
