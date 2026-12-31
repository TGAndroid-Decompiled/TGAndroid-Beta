package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pv1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public pv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null && ux1Var.length() > 0) {
                    return chatActivityEnterView.r1(view);
                }
                return false;
            default:
                float f2 = ChatActivityEnterView.s9;
                return chatActivityEnterView.r1(view);
        }
    }
}
