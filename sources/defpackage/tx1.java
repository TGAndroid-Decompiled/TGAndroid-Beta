package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class tx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final ov7 c;

    public tx1(ov7 ov7Var, boolean z, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ov7Var;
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
                xlb xlbVar = (xlb) ov7Var;
                xlbVar.B2 = false;
                xlbVar.Y0.x(7, true);
                if (z2) {
                    xlbVar.p(true);
                    return;
                }
                return;
        }
    }
}
