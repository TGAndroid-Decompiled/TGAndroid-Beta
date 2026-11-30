package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ow1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final hq7 c;

    public ow1(hq7 hq7Var, boolean z, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) hq7Var;
                int i = ChatActivityEnterView.X7;
                if (fc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    hl.e3(new yv1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                qfb qfbVar = (qfb) hq7Var;
                qfbVar.B2 = false;
                qfbVar.Y0.x(7, true);
                if (z2) {
                    qfbVar.p(true);
                    return;
                }
                return;
        }
    }
}
