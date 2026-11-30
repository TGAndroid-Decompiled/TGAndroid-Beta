package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ow1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final ap7 c;

    public ow1(ap7 ap7Var, boolean z, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ap7Var;
                int i = ChatActivityEnterView.X7;
                if (ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) == null) {
                    z = false;
                }
                if (z || z2) {
                    gl.e3(new yv1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                jeb jebVar = (jeb) ap7Var;
                jebVar.A2 = false;
                jebVar.Y0.x(7, true);
                if (z2) {
                    jebVar.p(true);
                    return;
                }
                return;
        }
    }
}
