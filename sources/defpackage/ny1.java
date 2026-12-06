package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 implements sd9 {
    public final ChatActivityEnterView a;

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof fq0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((fq0) view).getCommand() + " ");
            chatActivityEnterView.n0.c();
            return true;
        }
        return false;
    }
}
