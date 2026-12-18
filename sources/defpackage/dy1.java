package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dy1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public dy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.P0 = null;
                return;
            default:
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.P0 = null;
                return;
        }
    }
}
