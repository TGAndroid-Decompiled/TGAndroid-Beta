package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qz1 extends xr0 {
    public final ChatActivityEnterView E;

    public qz1(ChatActivityEnterView chatActivityEnterView, Context context, ewb ewbVar) {
        super(context, ewbVar);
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
