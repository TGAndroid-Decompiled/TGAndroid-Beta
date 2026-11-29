package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qw1 implements View.OnLongClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public qw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null && ty1Var.length() > 0) {
                    return chatActivityEnterView.m1(view);
                }
                return false;
            default:
                int i2 = ChatActivityEnterView.f8;
                return chatActivityEnterView.m1(view);
        }
    }
}
