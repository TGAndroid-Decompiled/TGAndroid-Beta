package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mz1 extends ks0 {
    public final ChatActivityEnterView H;

    public mz1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(context, uleVar);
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
