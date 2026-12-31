package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ky1 extends bs0 {
    public final ChatActivityEnterView H;

    public ky1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar) {
        super(context, wueVar);
        this.H = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.Z0 != null && chatActivityEnterView.g4 == 1) {
            chatActivityEnterView.R3.v(f);
        }
    }
}
