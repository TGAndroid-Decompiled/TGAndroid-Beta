package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final ax7 c;

    public nx1(ax7 ax7Var, boolean z, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ax7Var;
                float f = ChatActivityEnterView.s9;
                if (od.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    nm.i3(new vw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                rlb rlbVar = (rlb) ax7Var;
                rlbVar.E2 = false;
                rlbVar.b1.x(7, true);
                if (z2) {
                    rlbVar.p(true);
                    return;
                }
                return;
        }
    }
}
