package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oy1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final r18 c;

    public oy1(r18 r18Var, boolean z, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r18Var;
                float f = ChatActivityEnterView.j9;
                if (qc.b(chatActivityEnterView.U, chatActivityEnterView.m()) == null) {
                    z = false;
                }
                if (z || z2) {
                    cm.g3(new xx1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                qtb qtbVar = (qtb) r18Var;
                qtbVar.E2 = false;
                qtbVar.b1.x(7, true);
                if (z2) {
                    qtbVar.p(true);
                    return;
                }
                return;
        }
    }
}
