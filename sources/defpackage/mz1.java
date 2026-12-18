package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mz1 implements rm9 {
    public final ChatActivityEnterView a;

    public mz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof br0) {
            ChatActivityEnterView chatActivityEnterView = this.a;
            chatActivityEnterView.setFieldText(((br0) view).getCommand() + " ");
            chatActivityEnterView.q0.c();
            return true;
        }
        return false;
    }
}
