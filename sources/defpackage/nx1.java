package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final zr7 c;

    public nx1(zr7 zr7Var, boolean z, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zr7Var;
                int i = ChatActivityEnterView.Y7;
                if (mc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    ol.e3(new xw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                nhb nhbVar = (nhb) zr7Var;
                nhbVar.B2 = false;
                nhbVar.Y0.x(7, true);
                if (z2) {
                    nhbVar.p(true);
                    return;
                }
                return;
        }
    }
}
