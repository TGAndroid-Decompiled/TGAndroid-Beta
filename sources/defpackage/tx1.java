package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tx1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public tx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                return chatActivityEnterView.j1(view);
            default:
                int i2 = ChatActivityEnterView.W7;
                ez1 ez1Var = chatActivityEnterView.F0;
                if (ez1Var != null && ez1Var.length() > 0) {
                    return chatActivityEnterView.j1(view);
                }
                return false;
        }
    }
}
