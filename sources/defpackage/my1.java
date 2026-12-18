package defpackage;

import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class my1 implements yvc {
    public final byte a;
    public final ChatActivityEnterView b;

    public my1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.w0((Canvas) obj, false);
                return;
            case 1:
                chatActivityEnterView.E1((TL_iv.RichMessage) obj);
                return;
            default:
                CharSequence charSequence = (CharSequence) obj;
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.I0.setText(charSequence);
                chatActivityEnterView.I0.setSelection(charSequence.length(), charSequence.length());
                return;
        }
    }
}
