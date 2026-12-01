package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final gr7 c;

    public ax1(gr7 gr7Var, boolean z, byte b) {
        this.a = b;
        this.c = gr7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        gr7 gr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) gr7Var;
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
                rgb rgbVar = (rgb) gr7Var;
                rgbVar.B2 = false;
                rgbVar.Y0.x(7, true);
                if (z2) {
                    rgbVar.p(true);
                    return;
                }
                return;
        }
    }
}
