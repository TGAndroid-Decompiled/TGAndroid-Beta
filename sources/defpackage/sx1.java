package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final ut7 c;

    public sx1(ut7 ut7Var, boolean z, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ut7Var;
                int i = ChatActivityEnterView.W7;
                if (pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    ul.f3(new cx1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                kjb kjbVar = (kjb) ut7Var;
                kjbVar.B2 = false;
                kjbVar.Y0.x(7, true);
                if (z2) {
                    kjbVar.p(true);
                    return;
                }
                return;
        }
    }
}
