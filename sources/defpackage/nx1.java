package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final kp7 c;

    public nx1(kp7 kp7Var, boolean z, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kp7Var;
                int i = ChatActivityEnterView.f8;
                if (gd.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    hm.d3(new vw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                seb sebVar = (seb) kp7Var;
                sebVar.B2 = false;
                sebVar.Y0.x(7, true);
                if (z2) {
                    sebVar.p(true);
                    return;
                }
                return;
        }
    }
}
