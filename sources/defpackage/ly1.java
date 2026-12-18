package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ly1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public ly1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                return chatActivityEnterView.m1(view);
            default:
                float f2 = ChatActivityEnterView.j9;
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null && yz1Var.length() > 0) {
                    return chatActivityEnterView.m1(view);
                }
                return false;
        }
    }
}
