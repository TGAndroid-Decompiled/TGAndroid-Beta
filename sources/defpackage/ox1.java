package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ox1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final as7 c;

    public ox1(as7 as7Var, boolean z, byte b) {
        this.a = b;
        this.c = as7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) as7Var;
                int i = ChatActivityEnterView.Y7;
                if (nc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    pl.f3(new yw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                ohb ohbVar = (ohb) as7Var;
                ohbVar.B2 = false;
                ohbVar.Y0.x(7, true);
                if (z2) {
                    ohbVar.p(true);
                    return;
                }
                return;
        }
    }
}
