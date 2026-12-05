package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final nt7 c;

    public nx1(nt7 nt7Var, boolean z, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nt7Var;
                int i = ChatActivityEnterView.Y7;
                if (nc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    pl.f3(new xw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                bjb bjbVar = (bjb) nt7Var;
                bjbVar.B2 = false;
                bjbVar.Y0.x(7, true);
                if (z2) {
                    bjbVar.p(true);
                    return;
                }
                return;
        }
    }
}
