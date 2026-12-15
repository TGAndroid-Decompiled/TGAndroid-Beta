package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final qv7 c;

    public tx1(qv7 qv7Var, boolean z, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) qv7Var;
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
                zlb zlbVar = (zlb) qv7Var;
                zlbVar.B2 = false;
                zlbVar.Y0.x(7, true);
                if (z2) {
                    zlbVar.p(true);
                    return;
                }
                return;
        }
    }
}
