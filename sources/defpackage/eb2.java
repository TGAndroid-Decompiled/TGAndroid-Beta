package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class eb2 implements View.OnClickListener {
    public final byte a;
    public final ob2 b;

    public eb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((mb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ob2Var.getParentActivity());
                String M0 = fg6.M0(2131689472, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                if (ob2Var.b0) {
                    wdVar.U = ul.U2(fg6.a0("RevokeLinkAlertChannel", null, 2131745693, ob2Var.getMessagesController().P2 + "/" + se2.K(currentChannel, false), currentChannel.title));
                } else {
                    wdVar.U = ul.U2(fg6.a0("RevokeLinkAlert", null, 2131745694, ob2Var.getMessagesController().P2 + "/" + se2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131745696, null), new j92(ob2Var, currentChannel, (byte) 2));
                ob2Var.showDialog(wdVar);
                return;
            case 1:
                if (!ob2Var.W) {
                    ob2Var.W = true;
                    ob2Var.h0();
                    return;
                }
                return;
            case 2:
                if (ob2Var.W) {
                    if (!ob2Var.d0) {
                        ob2Var.f0();
                        return;
                    }
                    ob2Var.W = false;
                    ob2Var.h0();
                    return;
                }
                return;
            case 3:
                to6 to6Var = new to6(ob2Var.a0, 0, 0L);
                to6Var.m0(ob2Var.Z, ob2Var.m0);
                ob2Var.presentFragment(to6Var);
                return;
            default:
                boolean z = !ob2Var.c0;
                ob2Var.c0 = z;
                ((osb) view).setChecked(z);
                return;
        }
    }
}
