package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hz1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final a38 c;

    public hz1(a38 a38Var, boolean z, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) a38Var;
                float f = ChatActivityEnterView.s9;
                if (sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    an.i3(new py1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                lvb lvbVar = (lvb) a38Var;
                lvbVar.E2 = false;
                lvbVar.b1.x(7, true);
                if (z2) {
                    lvbVar.p(true);
                    return;
                }
                return;
        }
    }
}
