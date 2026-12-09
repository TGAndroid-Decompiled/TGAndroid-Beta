package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jb2 implements View.OnClickListener {
    public final byte a;
    public final tb2 b;

    public jb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tb2Var.getParentActivity());
                String M0 = kh6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (tb2Var.b0) {
                    deVar.U = bm.V2(kh6.a0("RevokeLinkAlertChannel", null, 2131745684, tb2Var.getMessagesController().P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
                } else {
                    deVar.U = bm.V2(kh6.a0("RevokeLinkAlert", null, 2131745685, tb2Var.getMessagesController().P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131745687, null), new n92(tb2Var, currentChannel, (byte) 2));
                tb2Var.showDialog(deVar);
                return;
            case 1:
                if (!tb2Var.W) {
                    tb2Var.W = true;
                    tb2Var.h0();
                    return;
                }
                return;
            case 2:
                if (tb2Var.W) {
                    if (!tb2Var.d0) {
                        tb2Var.f0();
                        return;
                    }
                    tb2Var.W = false;
                    tb2Var.h0();
                    return;
                }
                return;
            case 3:
                aq6 aq6Var = new aq6(tb2Var.a0, 0, 0L);
                aq6Var.m0(tb2Var.Z, tb2Var.m0);
                tb2Var.presentFragment(aq6Var);
                return;
            default:
                boolean z = !tb2Var.c0;
                tb2Var.c0 = z;
                ((ktb) view).setChecked(z);
                return;
        }
    }
}
