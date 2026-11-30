package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class s92 implements View.OnClickListener {
    public final byte a;
    public final ca2 b;

    public s92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ca2Var.getParentActivity());
                String M0 = xd6.M0(2131689472, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                if (ca2Var.b0) {
                    idVar.U = hl.T2(xd6.a0("RevokeLinkAlertChannel", null, 2131745740, ca2Var.getMessagesController().N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
                } else {
                    idVar.U = hl.T2(xd6.a0("RevokeLinkAlert", null, 2131745741, ca2Var.getMessagesController().N2 + "/" + gd2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131745743, null), new x72(ca2Var, currentChannel, (byte) 2));
                ca2Var.showDialog(idVar);
                return;
            case 1:
                if (!ca2Var.W) {
                    ca2Var.W = true;
                    ca2Var.g0();
                    return;
                }
                return;
            case 2:
                if (ca2Var.W) {
                    if (!ca2Var.d0) {
                        ca2Var.e0();
                        return;
                    }
                    ca2Var.W = false;
                    ca2Var.g0();
                    return;
                }
                return;
            case 3:
                lm6 lm6Var = new lm6(ca2Var.a0, 0, 0L);
                lm6Var.l0(ca2Var.Z, ca2Var.m0);
                ca2Var.presentFragment(lm6Var);
                return;
            default:
                boolean z = !ca2Var.c0;
                ca2Var.c0 = z;
                ((tob) view).setChecked(z);
                return;
        }
    }
}
