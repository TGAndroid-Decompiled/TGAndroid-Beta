package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class g12 extends it0 {
    public final ChatActivityEnterView H;

    public g12(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar) {
        super(context, krdVar);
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
