package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 extends w34 {
    public final ChatActivityEnterView X2;

    public ny1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, lqb lqbVar, ViewGroup viewGroup, boolean z2, wue wueVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, lqbVar, viewGroup, z2, wueVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 != null && chatActivityEnterView.g4 == 0) {
            chatActivityEnterView.R3.v(f);
        }
    }
}
