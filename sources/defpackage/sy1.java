package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 implements xe9 {
    public final ChatActivityEnterView a;

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof kq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((kq0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
