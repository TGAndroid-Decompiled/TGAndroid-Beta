package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final uv7 c;

    public nx1(uv7 uv7Var, boolean z, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) uv7Var;
                float f = ChatActivityEnterView.s9;
                if (od.b(chatActivityEnterView.U, chatActivityEnterView.n()) == null) {
                    z = false;
                }
                if (z || z2) {
                    nm.i3(new vw1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                xjb xjbVar = (xjb) uv7Var;
                xjbVar.E2 = false;
                xjbVar.b1.x(7, true);
                if (z2) {
                    xjbVar.p(true);
                    return;
                }
                return;
        }
    }
}
