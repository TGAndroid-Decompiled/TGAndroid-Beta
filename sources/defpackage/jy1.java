package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jy1 implements cc9 {
    public final ChatActivityEnterView a;

    public jy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof aq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((aq0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
