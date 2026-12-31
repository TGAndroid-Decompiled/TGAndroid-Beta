package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jw1 implements yjf {
    public final byte a;
    public final ChatActivityEnterView b;

    public jw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.x0((Canvas) obj, false);
                return;
            case 1:
                chatActivityEnterView.J1((trc) obj);
                return;
            default:
                CharSequence charSequence = (CharSequence) obj;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.I0.setText(charSequence);
                chatActivityEnterView.I0.setSelection(charSequence.length(), charSequence.length());
                return;
        }
    }
}
