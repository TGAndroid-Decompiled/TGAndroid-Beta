package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final kv7 c;

    public sx1(kv7 kv7Var, boolean z, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kv7Var;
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
                nlb nlbVar = (nlb) kv7Var;
                nlbVar.B2 = false;
                nlbVar.Y0.x(7, true);
                if (z2) {
                    nlbVar.p(true);
                    return;
                }
                return;
        }
    }
}
