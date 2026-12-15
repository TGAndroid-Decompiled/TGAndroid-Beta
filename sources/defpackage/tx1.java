package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final nv7 c;

    public tx1(nv7 nv7Var, boolean z, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nv7Var;
                int i = ChatActivityEnterView.U7;
                if (qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    bm.g3(new dx1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                ulb ulbVar = (ulb) nv7Var;
                ulbVar.B2 = false;
                ulbVar.Y0.x(7, true);
                if (z2) {
                    ulbVar.p(true);
                    return;
                }
                return;
        }
    }
}
