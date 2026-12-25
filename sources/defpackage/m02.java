package defpackage;

import android.app.Dialog;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m02 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final Dialog b;
    public final ChatActivityEnterView c;

    public m02(ChatActivityEnterView chatActivityEnterView, Dialog dialog, byte b) {
        this.a = b;
        this.c = chatActivityEnterView;
        this.b = dialog;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Dialog dialog = this.b;
        ChatActivityEnterView chatActivityEnterView = this.c;
        switch (b) {
            case 0:
                chatActivityEnterView.t0.getViewTreeObserver().removeOnPreDrawListener(this);
                chatActivityEnterView.t0.postDelayed(new xq1(dialog, (byte) 15), 100L);
                return true;
            default:
                chatActivityEnterView.t0.getViewTreeObserver().removeOnPreDrawListener(this);
                chatActivityEnterView.t0.postDelayed(new xq1(dialog, (byte) 15), 100L);
                return true;
        }
    }
}
