package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final nu7 c;

    public sx1(nu7 nu7Var, boolean z, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nu7Var;
                int i = ChatActivityEnterView.W7;
                if (pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    am.g3(new dx1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                bkb bkbVar = (bkb) nu7Var;
                bkbVar.B2 = false;
                bkbVar.Y0.x(7, true);
                if (z2) {
                    bkbVar.p(true);
                    return;
                }
                return;
        }
    }
}
