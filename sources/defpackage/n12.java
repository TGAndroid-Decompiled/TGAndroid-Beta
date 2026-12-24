package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class n12 extends nt0 {
    public final ChatActivityEnterView H;

    public n12(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar) {
        super(context, h8cVar);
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
