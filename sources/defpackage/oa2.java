package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oa2 implements View.OnClickListener {
    public final byte a;
    public final ya2 b;

    public oa2(ya2 ya2Var, byte b) {
        this.a = b;
        this.b = ya2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ya2 ya2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ya2Var.getParentActivity());
                String M0 = nd6.M0(2131689472, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                if (ya2Var.b0) {
                    ieVar.U = hm.S2(nd6.a0("RevokeLinkAlertChannel", null, 2131745716, ya2Var.getMessagesController().N2 + "/" + de2.K(currentChannel, false), currentChannel.title));
                } else {
                    ieVar.U = hm.S2(nd6.a0("RevokeLinkAlert", null, 2131745717, ya2Var.getMessagesController().N2 + "/" + de2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131745719, null), new t82(ya2Var, currentChannel, (byte) 2));
                ya2Var.showDialog(ieVar);
                return;
            case 1:
                if (!ya2Var.W) {
                    ya2Var.W = true;
                    ya2Var.h0();
                    return;
                }
                return;
            case 2:
                if (ya2Var.W) {
                    if (!ya2Var.d0) {
                        ya2Var.f0();
                        return;
                    }
                    ya2Var.W = false;
                    ya2Var.h0();
                    return;
                }
                return;
            case 3:
                cm6 cm6Var = new cm6(ya2Var.a0, 0, 0L);
                cm6Var.m0(ya2Var.Z, ya2Var.m0);
                ya2Var.presentFragment(cm6Var);
                return;
            default:
                boolean z = !ya2Var.c0;
                ya2Var.c0 = z;
                ((xnb) view).setChecked(z);
                return;
        }
    }
}
