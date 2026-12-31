package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lw1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final ss7 c;

    public lw1(ss7 ss7Var, boolean z, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ss7Var;
                float f = ChatActivityEnterView.s9;
                if (qd.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    pm.i3(new tv1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                neb nebVar = (neb) ss7Var;
                nebVar.E2 = false;
                nebVar.b1.x(7, true);
                if (z2) {
                    nebVar.p(true);
                    return;
                }
                return;
        }
    }
}
