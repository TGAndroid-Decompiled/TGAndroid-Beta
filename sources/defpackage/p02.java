package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class p02 extends ns0 {
    public final ChatActivityEnterView H;

    public p02(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.H = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.Z0 != null && chatActivityEnterView.g4 == 1) {
            chatActivityEnterView.R3.h(f);
        }
    }
}
