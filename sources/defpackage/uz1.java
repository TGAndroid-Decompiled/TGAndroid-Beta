package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uz1 extends wr0 {
    public final ChatActivityEnterView E;

    public uz1(ChatActivityEnterView chatActivityEnterView, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.E = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.E;
        if (chatActivityEnterView.W0 != null && chatActivityEnterView.d4 == 1) {
            chatActivityEnterView.O3.n(f);
        }
    }
}
