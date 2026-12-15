package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oy1 implements qf9 {
    public final ChatActivityEnterView a;

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof lq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((lq0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
