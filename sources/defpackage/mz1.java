package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mz1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final r28 c;

    public mz1(r28 r28Var, boolean z, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r28Var;
                float f = ChatActivityEnterView.s9;
                if (sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    cn.h3(new uy1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                uub uubVar = (uub) r28Var;
                uubVar.E2 = false;
                uubVar.b1.x(7, true);
                if (z2) {
                    uubVar.p(true);
                    return;
                }
                return;
        }
    }
}
