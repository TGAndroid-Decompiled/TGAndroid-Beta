package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oz1 extends t54 {
    public final ChatActivityEnterView X2;

    public oz1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, vub vubVar, ViewGroup viewGroup, boolean z2, wie wieVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, vubVar, viewGroup, z2, wieVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 != null && chatActivityEnterView.g4 == 0) {
            chatActivityEnterView.R3.i(f);
        }
    }
}
