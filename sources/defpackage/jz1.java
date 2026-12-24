package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jz1 extends vr0 {
    public final ChatActivityEnterView E;

    public jz1(ChatActivityEnterView chatActivityEnterView, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.E = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.E;
        if (chatActivityEnterView.W0 != null && chatActivityEnterView.d4 == 1) {
            chatActivityEnterView.O3.m(f);
        }
    }
}
