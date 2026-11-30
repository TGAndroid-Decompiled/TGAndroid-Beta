package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lw1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public lw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                return chatActivityEnterView.k1(view);
            default:
                int i2 = ChatActivityEnterView.X7;
                wx1 wx1Var = chatActivityEnterView.F0;
                if (wx1Var != null && wx1Var.length() > 0) {
                    return chatActivityEnterView.k1(view);
                }
                return false;
        }
    }
}
