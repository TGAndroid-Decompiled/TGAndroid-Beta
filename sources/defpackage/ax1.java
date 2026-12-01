package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final kr7 c;

    public ax1(kr7 kr7Var, boolean z, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kr7Var;
                int i = ChatActivityEnterView.X7;
                if (ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    gl.e3(new kw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                vgb vgbVar = (vgb) kr7Var;
                vgbVar.B2 = false;
                vgbVar.Y0.x(7, true);
                if (z2) {
                    vgbVar.p(true);
                    return;
                }
                return;
        }
    }
}
