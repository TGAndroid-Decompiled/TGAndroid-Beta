package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lz1 extends lr0 {
    public final ChatActivityEnterView E;

    public lz1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar) {
        super(context, rtbVar);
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
