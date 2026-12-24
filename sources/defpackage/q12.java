package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class q12 extends p94 {
    public final ChatActivityEnterView X2;

    public q12(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z2, h8c h8cVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, chatFull, viewGroup, z2, h8cVar, z3, z4);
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
