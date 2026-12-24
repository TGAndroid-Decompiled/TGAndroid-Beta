package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oz1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final f38 c;

    public oz1(f38 f38Var, boolean z, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) f38Var;
                float f = ChatActivityEnterView.s9;
                if (sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    cn.h3(new wy1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                svb svbVar = (svb) f38Var;
                svbVar.E2 = false;
                svbVar.b1.x(7, true);
                if (z2) {
                    svbVar.p(true);
                    return;
                }
                return;
        }
    }
}
