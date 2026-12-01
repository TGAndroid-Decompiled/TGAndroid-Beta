package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final jr7 c;

    public ax1(jr7 jr7Var, boolean z, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) jr7Var;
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
                ugb ugbVar = (ugb) jr7Var;
                ugbVar.B2 = false;
                ugbVar.Y0.x(7, true);
                if (z2) {
                    ugbVar.p(true);
                    return;
                }
                return;
        }
    }
}
