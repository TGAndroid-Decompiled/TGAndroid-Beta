package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hy1 implements k99 {
    public final ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof cq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((cq0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
