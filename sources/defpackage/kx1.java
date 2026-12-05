package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kx1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public kx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                return chatActivityEnterView.j1(view);
            default:
                int i2 = ChatActivityEnterView.Y7;
                vy1 vy1Var = chatActivityEnterView.F0;
                if (vy1Var != null && vy1Var.length() > 0) {
                    return chatActivityEnterView.j1(view);
                }
                return false;
        }
    }
}
