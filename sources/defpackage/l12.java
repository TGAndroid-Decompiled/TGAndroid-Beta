package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class l12 extends mt0 {
    public final ChatActivityEnterView H;

    public l12(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.H = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.Z0 != null && chatActivityEnterView.g4 == 1) {
            chatActivityEnterView.R3.i(f);
        }
    }
}
